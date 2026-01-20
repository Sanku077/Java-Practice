package com.bitsnbytes.product.mapper;

import com.bitsnbytes.product.dto.ProductDTO;
import com.bitsnbytes.product.entity.Category;
import com.bitsnbytes.product.entity.Product;

public class ProductMapper {

    public static ProductDTO ProductEnityToDto(Product product){
//        ProductDTO productDTO = new ProductDTO();
//        productDTO.setId((product.getId()));
//        productDTO.setName(product.getName());
//        productDTO.setDescription((product.getDescription()));
//        productDTO.setPrice(product.getPrice());
//        productDTO.setCategoryId(product.getCategory().getId());
        return new ProductDTO(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getCategory().getId()
        );
    }

    public static Product DtotoProductEntity(ProductDTO productDTO, Category category){
        Product product = new Product();
        product.setName(productDTO.getName());
        product.setDescription((productDTO.getDescription()));
        product.setPrice(productDTO.getPrice());
        product.setCategory(category);
        return  product;
    }
}
