package com.anil.productapiclient.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class Product {
    private String id;
    private String name;
    private ProductData data;
}
