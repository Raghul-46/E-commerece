package com.ecommerce.services;

import com.ecommerce.dtos.ProductDto;
import java.util.List;

public interface ProductService {

    /**
     * Creates a new product and associates it with a seller.
     */
    ProductDto addProduct(ProductDto productDto);

    /**
     * Updates an existing product.
     */
    ProductDto updateProduct(Long productId, ProductDto productDto);

    /**
     * Retrieves a single product by its ID.
     */
    ProductDto getProductById(Long productId);

    /**
     * Retrieves a list of all products in the system.
     * (Used by Customer, Admin, and Seller dashboards).
     */
    List<ProductDto> getAllProducts();

    /**
     * Deletes a product by its ID.
     */
    void deleteProduct(Long productId);
}