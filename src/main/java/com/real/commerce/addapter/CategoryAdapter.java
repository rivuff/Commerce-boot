package com.real.commerce.addapter;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.real.commerce.DTO.CreateCategoryResponseDTO;
import com.real.commerce.DTO.GetCategoryResponseDTO;
import com.real.commerce.schema.Category;

import lombok.Builder;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
@Builder
public class CategoryAdapter {
    
    public CreateCategoryResponseDTO mapToCreateCategoryResponseDTO(Category category){
        CreateCategoryResponseDTO categoryResponseDTO = CreateCategoryResponseDTO.builder()
                                                    .name(category.getName()).build();

        return categoryResponseDTO;
    }

    public GetCategoryResponseDTO mapToGetCategoryResponseDTO(Category category){
        GetCategoryResponseDTO categoryResponseDTO = GetCategoryResponseDTO.builder()
                                                        .id(category.getId())
                                                        .name(category.getName())
                                                        .createdAt(category.getCreatedAt())
                                                        .updatedAt(category.getUpdatedAt())
                                                        .build();

        return categoryResponseDTO;
        
    }

    public List<GetCategoryResponseDTO> mapTOGetCategoryResponseDTOList(List<Category> categories){

        List<GetCategoryResponseDTO> categoryResponseDTOs = 
                                            categories.stream().map(this:: mapToGetCategoryResponseDTO)
                                            .collect(Collectors.toList());

        return categoryResponseDTOs;
    }

}
