package com.anil.productapiclient.service;

import com.anil.productapiclient.model.Product;
import com.anil.productapiclient.model.ProductData;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ProductService {
    private static final String API_URL = "https://api.restful-api.dev/objects";
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    public ProductService(RestTemplate restTemplate, ObjectMapper objectMapper) {
        this.restTemplate = restTemplate;
        this.objectMapper = objectMapper;
    }

    // ✅ 1. Fetch all products
    public List<Product> getAllProducts() {
        String json = restTemplate.getForObject(API_URL, String.class);
        try {
            return objectMapper.readValue(json, new TypeReference<>() {});
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    // ✅ 2. Filter where price < 600
    public List<Product> getProductsBelowPrice(double priceLimit) {
        return getAllProducts().stream()
                .filter(product -> {
                    Object price = Optional.ofNullable(product.getData())
                            .map(ProductData::getOthers)
                            .map(map -> map.getOrDefault("price", map.get("Price")))
                            .orElse(null);
                    if (price instanceof Number) {
                        return ((Number) price).doubleValue() < priceLimit;
                    }
                    try {
                        return price != null && Double.parseDouble(price.toString()) < priceLimit;
                    } catch (Exception e) {
                        return false;
                    }
                })
                .collect(Collectors.toList());
    }

    // ✅ 3. Search by name
    public List<Product> getProductsByName(String name) {
        return getAllProducts().stream()
                .filter(product -> product.getName() != null && product.getName().equalsIgnoreCase(name))
                .collect(Collectors.toList());
    }
}
