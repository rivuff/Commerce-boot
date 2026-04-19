package com.real.commerce.controller;

import java.util.List;
import java.util.Locale.Category;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.real.commerce.DTO.CreateCategoryRequestDTO;
import com.real.commerce.DTO.CreateCategoryResponseDTO;
import com.real.commerce.DTO.GetCategoryResponseDTO;
import com.real.commerce.service.CategoryService;
import com.real.commerce.utils.ApiResponse;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {
    
    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<ApiResponse<CreateCategoryResponseDTO>> createCategory(@RequestBody CreateCategoryRequestDTO categoryRequestDTO){
        CreateCategoryResponseDTO categoryResponseDTO = categoryService.createCategory(categoryRequestDTO);

        return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success(categoryResponseDTO, "new Category Created"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<GetCategoryResponseDTO>> getCategoryById(@PathVariable Long id){
        GetCategoryResponseDTO categoryResponseDTO = categoryService.getCategoryById(id);

        return ResponseEntity.status(HttpStatus.OK).body(
            ApiResponse.success(categoryResponseDTO, "Category with id " + id + " found")
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<GetCategoryResponseDTO>>> getAllCategory(){
        List<GetCategoryResponseDTO> categoryResponseDTOs = categoryService.getAllCategories();

        return ResponseEntity.status(HttpStatus.OK).body(
            ApiResponse.success(categoryResponseDTOs, "Found all the categories")
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteCategory(@PathVariable Long id){
        categoryService.deleteCategory(id);

        return ResponseEntity.status(HttpStatus.OK).body(
            ApiResponse.success(null, "Category with id " + id + " is deleted")
        );
    }

}
