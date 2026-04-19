package com.real.commerce.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.real.commerce.DTO.CreateProductRequestDTO;
import com.real.commerce.DTO.CreateProductResponseDTO;
import com.real.commerce.DTO.GetDetaildProductResponseDTO;
import com.real.commerce.DTO.GetProductResponseDTO;
import com.real.commerce.service.ProductService;
import com.real.commerce.utils.ApiResponse;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ApiResponse<CreateProductResponseDTO>> createProduct(
            @RequestBody CreateProductRequestDTO productRequestDTO) {
        CreateProductResponseDTO productResponseDTO = productService.createProduct(productRequestDTO);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(productResponseDTO, "New product created"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<GetProductResponseDTO>>> getAllProducts() {
        List<GetProductResponseDTO> products = productService.getAllProducts();

        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(products, "Found all products"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<GetProductResponseDTO>> getProductById(@PathVariable Long id) {
        GetProductResponseDTO product = productService.getProductById(id);

        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(product, "Product with id " + id + " found"));
    }

    @GetMapping("/{id}/details")
    public ResponseEntity<ApiResponse<GetDetaildProductResponseDTO>> getProductDetailsById(@PathVariable Long id) {
        GetDetaildProductResponseDTO product = productService.getProductDetailsById(id);

        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(product, "Product details for id " + id + " found"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CreateProductResponseDTO>> updateProduct(
            @PathVariable Long id,
            @RequestBody CreateProductRequestDTO productRequestDTO) {
        CreateProductResponseDTO updated = productService.updateProduct(id, productRequestDTO);

        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(updated, "Product with id " + id + " updated"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);

        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(null, "Product with id " + id + " deleted"));
    }
}

