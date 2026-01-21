package com.bitsnbytes.product.service;

import com.bitsnbytes.product.dto.ProductDTO;
import com.bitsnbytes.product.entity.Category;
import com.bitsnbytes.product.entity.Product;
import com.bitsnbytes.product.mapper.CategoryMapper;
import com.bitsnbytes.product.mapper.ProductMapper;
import com.bitsnbytes.product.repository.CategoryRepository;
import com.bitsnbytes.product.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {

    @Autowired
    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    public ProductDTO createProduct(ProductDTO productDTO){
        //first check if category id present or not
        Category category = categoryRepository.findById(productDTO.getCategoryId()).orElseThrow(() -> new RuntimeException("Category not Found"));
        Product product =  ProductMapper.DtotoProductEntity(productDTO, category);
        product = productRepository.save(product);
        return ProductMapper.ProductEnityToDto(product);
    }

    public List<ProductDTO> getAllProduct(){
        return productRepository.findAll().stream().map(ProductMapper::ProductEnityToDto).toList();
    }

    public ProductDTO getProductById(Long Id){
        Product product  = productRepository.findById(Id).orElseThrow(() -> new RuntimeException("Product not found"));
        return ProductMapper.ProductEnityToDto(product);
    }

    public void deleteProduct(Long Id){
        productRepository.deleteById(Id);

    }

    public ProductDTO updateProduct(Long Id, ProductDTO productDTO){
        Product product = productRepository.findById(Id).orElseThrow(() -> new RuntimeException("Product not found"));
        Category category = categoryRepository.findById(productDTO.getCategoryId()).orElseThrow(() -> new RuntimeException("Category not found"));
        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setCategory(category);
        productRepository.save(product);
        return ProductMapper.ProductEnityToDto(product);
    }
}
