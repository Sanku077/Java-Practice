package com.bitsnbytes.product.service;

import com.bitsnbytes.product.dto.CategoryDTO;
import com.bitsnbytes.product.entity.Category;
import com.bitsnbytes.product.mapper.CategoryMapper;
import com.bitsnbytes.product.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    // createCategory
    public  CategoryDTO createCategory(CategoryDTO categoryDTO){
        Category category = CategoryMapper.DtoToCategoryEntity(categoryDTO);
        category = categoryRepository.save(category);
        return CategoryMapper.CategoryEntityToDto(category);
    }
    // getAllCategories
    // getCategoryById
    // deleteCategory
}
