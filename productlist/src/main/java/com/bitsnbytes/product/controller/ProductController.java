package com.bitsnbytes.product.controller;

import com.bitsnbytes.product.dto.ProductDTO;
import com.bitsnbytes.product.entity.Product;
import com.bitsnbytes.product.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    private ProductService productService;
    // getAllProduct
    @GetMapping
    public List<ProductDTO> getAllProduct(){
        return productService.getAllProduct();
    }
    // createProduct
    @PostMapping
    public ResponseEntity<ProductDTO> createProduct(@RequestBody ProductDTO productDTO){
        return new ResponseEntity<>(productService.createProduct(productDTO), HttpStatus.CREATED);
    }
    // updateProduct
    @PutMapping("/{Id}")
    public ProductDTO updateProduct(@PathVariable Long Id, @RequestBody ProductDTO productDTO){
        return productService.updateProduct(Id, productDTO);
    }
    // getProductById
    @GetMapping("/{Id}")
    public ProductDTO getProductById(@PathVariable Long Id){
        return productService.getProductById(Id);
    }
    // deleteProduct
    @DeleteMapping("/{Id}")
    public String deleteProduct(@PathVariable Long Id){
        productService.deleteProduct(Id);
        return "Product " + Id + " is deleted";
    }

}
