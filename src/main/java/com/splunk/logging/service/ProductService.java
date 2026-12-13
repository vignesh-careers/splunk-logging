package com.splunk.logging.service;

import com.splunk.logging.entity.Product;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class ProductService {

    List<Product> productList = new ArrayList<>();


    public Product addNewProduct(String productName, Integer quantity, String userName) {
        log.info("ProductService::addNewProduct product addition started.....");
        Product product = new Product();
        product.setProductId(productList.size()+1);
        product.setProductName(productName);
        product.setQuantity(quantity);
        product.setCreatedDate(LocalDateTime.now());
        product.setCreatedUser(userName);
        productList.add(product);
        log.info("ProductService::addNewProduct product addition ended.....");
        ObjectMapper mapper = new ObjectMapper();
        log.info("New Product {}", mapper.writeValueAsString(product));
        return product;
    }

    public Product getProduct(Integer productId) throws Exception {
        log.info("ProductService::getProduct product getting started.....");
        Product product = productList.get(productId);
        if (product == null) {
            throw new Exception("Product not found");
        }
        log.info("Returning product {}", product);
        log.info("ProductService::getProduct product getting ended.....");
        return product;
    }
}
