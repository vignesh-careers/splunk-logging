package com.splunk.logging.controller;

import com.splunk.logging.entity.Product;
import com.splunk.logging.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/splunk")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/add-new-product")
    public Product createProduct(
            @RequestParam("productName") String productName,
            @RequestParam("quantity") Integer quantity,
            @RequestParam("userName") String userName) {
        log.info("Creating product with name {} and quantity {}", productName, quantity);
        return productService.addNewProduct(productName, quantity, userName);
    }

    @GetMapping("/get-product-by-id")
    public Product getProductById(
            @RequestParam("productId") Integer productId) throws Exception {
        log.info("Getting product with id {}", productId);
        return productService.getProduct(productId);
    }
}
