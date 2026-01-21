package com.bitsnbytes.product.controller;

import com.bitsnbytes.product.dto.CategoryDTO;
import com.bitsnbytes.product.service.CategoryService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@AllArgsConstructor
public class CategoryController {

    private CategoryService categoryService;

    //getAllCategories
    @GetMapping
    public List<CategoryDTO> getAllCategories(){
        return categoryService.getAllCategories();
    }

    //createCategory
    @PostMapping
    public ResponseEntity<CategoryDTO> createCategory(@RequestBody CategoryDTO categoryDTO){
        return new ResponseEntity<>(categoryService.createCategory(categoryDTO), HttpStatus.CREATED);
    }

    //getCategoryById
    @GetMapping("/{Id}")
    public CategoryDTO getCategoryById(@PathVariable Long Id){
        return categoryService.getCategoryById(Id);
    }

    //deleteCategoryById
    @DeleteMapping("/{Id}")
    public String deleteCategoryById(@PathVariable Long Id){
        categoryService.deleteCategoryById(Id);
        return "Category "+ Id+" has been deleted!";
    }

}
