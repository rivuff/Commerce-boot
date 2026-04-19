package com.real.commerce.service;

import java.util.List;
import java.util.stream.Collectors;

import com.real.commerce.DTO.CreateProductRequestDTO;
import com.real.commerce.DTO.CreateProductResponseDTO;
import com.real.commerce.DTO.GetDetaildProductResponseDTO;
import com.real.commerce.DTO.GetProductResponseDTO;
import com.real.commerce.addapter.ProductAdapter;
import com.real.commerce.exception.ResourceNotFoundException;
import com.real.commerce.repository.ProductRepository;
import com.real.commerce.schema.Category;
import com.real.commerce.schema.Product;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {
    
    private final ProductRepository productRepository;
    private final CategoryService categoryService;
    private final ProductAdapter productAdapter;

    public CreateProductResponseDTO createProduct(CreateProductRequestDTO productRequestDTO){
        Category category = categoryService.getCategoryEntityById(productRequestDTO.getCategoryId());

        Product product = Product.builder()
                                    .title(productRequestDTO.getTitle())
                                    .description(productRequestDTO.getDescription())
                                    .price(productRequestDTO.getPrice())
                                    .category(category)
                                    .imageUrl(productRequestDTO.getImageURL())
                                    .rating(productRequestDTO.getRating())
                                    .build();

        productRepository.save(product);

        return productAdapter.mapToCreateProductResponseDTO(product);
    }

    public List<GetProductResponseDTO> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(productAdapter::mapToGetProductResponseDTO)
                .collect(Collectors.toList());
    }

    public GetProductResponseDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No product found for id: " + id));

        return productAdapter.mapToGetProductResponseDTO(product);
    }

    public GetDetaildProductResponseDTO getProductDetailsById(Long id) {
        List<Product> products = productRepository.findProductWithDetaildById(id);

        if(products.size() == 0){
            throw new ResourceNotFoundException("No product with id " + id + " found");
        }

        return productAdapter.mapToGetDetailedProductResponseDTO(products.get(0));
    }

    public CreateProductResponseDTO updateProduct(Long id, CreateProductRequestDTO productRequestDTO) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No product found for id: " + id));

        Category category = categoryService.getCategoryEntityById(productRequestDTO.getCategoryId());

        product.setTitle(productRequestDTO.getTitle());
        product.setDescription(productRequestDTO.getDescription());
        product.setPrice(productRequestDTO.getPrice());
        product.setCategory(category);
        product.setImageUrl(productRequestDTO.getImageURL());
        product.setRating(productRequestDTO.getRating());

        productRepository.save(product);

        return productAdapter.mapToCreateProductResponseDTO(product);
    }

    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No product found for id: " + id));

        productRepository.delete(product);
    }

    public List<GetProductResponseDTO> findProductByCategory(Long categoryId){

        List<Product> products = productRepository.findByCategory(categoryId);

        return products.stream()
                        .map(productAdapter:: mapToGetProductResponseDTO)
                        .collect(Collectors.toList());
    }
}
