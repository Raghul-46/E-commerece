package com.ecommerce.services;

import com.ecommerce.dtos.ProductDto;
import com.ecommerce.models.Product;
import com.ecommerce.models.User; // 🚩 ADDED: Import User model
import com.ecommerce.repositories.ProductRepository;
import com.ecommerce.repositories.UserRepository; // 🚩 ADDED: Import User repository
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository; // 🚩 ADDED: Inject UserRepository

    // 🚩 ADDED: Private helper to convert Entity -> DTO correctly
    private ProductDto convertToDto(Product product) {
        ProductDto dto = new ProductDto();
        BeanUtils.copyProperties(product, dto);
        
        // This assumes your Product entity has a 'private User user;' relationship
        if (product.getUser() != null) {
            dto.setUserId(product.getUser().getId());
        }
        return dto;
    }

    @Override
    public ProductDto addProduct(ProductDto productDto) {
        Product product = new Product();
        BeanUtils.copyProperties(productDto, product);

        // 🚩 ADDED: Find and associate the seller (User)
        // This relies on the frontend sending the 'userId' in the DTO
        if (productDto.getUserId() == null) {
            throw new RuntimeException("Product must have a seller (userId)");
        }
        User seller = userRepository.findById(productDto.getUserId())
                .orElseThrow(() -> new RuntimeException("Seller user not found with ID: " + productDto.getUserId()));
        
        product.setUser(seller); // Set the association

        product = productRepository.save(product);
        
        return convertToDto(product); // Use the new helper
    }

    @Override
    public ProductDto updateProduct(Long productId, ProductDto productDto) {
        Product product = productRepository.findById(productId).orElse(null);
        if (product == null) {
            return null; // Or throw exception
        }
        
        // Copy all fields *except* id and the user association
        BeanUtils.copyProperties(productDto, product, "id", "user");

        // 🚩 ADDED: Manually check if userId is in the DTO and update association
        // This ensures the link to the seller is not broken
        if (productDto.getUserId() != null) {
             User seller = userRepository.findById(productDto.getUserId())
                .orElseThrow(() -> new RuntimeException("Seller user not found with ID: " + productDto.getUserId()));
             product.setUser(seller);
        }

        product = productRepository.save(product);
        
        return convertToDto(product); // Use the new helper
    }

    @Override
    public ProductDto getProductById(Long productId) {
        Product product = productRepository.findById(productId).orElse(null);
        if (product == null) {
            return null; // Or throw exception
        }
        return convertToDto(product); // Use the new helper
    }

    @Override
    public List<ProductDto> getAllProducts() {
        List<Product> products = productRepository.findAll();
        
        // 🚩 MODIFIED: Use the new helper
        return products.stream()
                .map(this::convertToDto) // This now correctly adds the userId
                .collect(Collectors.toList());
    }

    @Override
    public void deleteProduct(Long productId) {
        // You might want to check if the product exists first, but this works
        productRepository.deleteById(productId);
    }
}