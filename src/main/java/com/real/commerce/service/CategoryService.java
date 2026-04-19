package com.real.commerce.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.real.commerce.DTO.CreateCategoryRequestDTO;
import com.real.commerce.DTO.CreateCategoryResponseDTO;
import com.real.commerce.DTO.GetCategoryResponseDTO;
import com.real.commerce.addapter.CategoryAdapter;
import com.real.commerce.exception.ResourceNotFoundException;
import com.real.commerce.repository.CategoryRepository;
import com.real.commerce.schema.Category;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
public class CategoryService {
    
    private final CategoryRepository categoryRepository;   
    private final CategoryAdapter categoryAddapter;
    
    public CreateCategoryResponseDTO createCategory(CreateCategoryRequestDTO createCategoryRequestDTO){

        System.out.println(createCategoryRequestDTO.getName());
        
        Category category = Category.builder()
                            .name(createCategoryRequestDTO.getName()).build();

        categoryRepository.save(category);

        return categoryAddapter.mapToCreateCategoryResponseDTO(category);
    }

    public GetCategoryResponseDTO getCategoryById(Long id){

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No category found for id: " + id));

        return categoryAddapter.mapToGetCategoryResponseDTO(category);
    }

    public Category getCategoryEntityById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No category found for id: " + id));
    }

    public List<GetCategoryResponseDTO> getAllCategories(){

        List<Category> categories = categoryRepository.findAll();

        return categoryAddapter.mapTOGetCategoryResponseDTOList(categories);
    }

    public void deleteCategory(Long id){
        Category category = categoryRepository.findById(id).
                                orElseThrow(()-> new ResourceNotFoundException("No category is this id is present"));

        categoryRepository.delete(category);
    }
}
