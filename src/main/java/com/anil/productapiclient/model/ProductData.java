package com.anil.productapiclient.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
public class ProductData {

    private Double price;
    private Double Price;

    private String color;
    private String Color;

    private String capacity;
    private String Capacity;

    private String generation;
    private String Generation;

    private Integer year;
    private String CPUModel;
    private String HardDiskSize;

    private String StrapColour;
    private String CaseSize;
    private String Description;

    private String ScreenSize;

    // Fallback for dynamic/unexpected keys
    private Map<String, Object> others = new HashMap<>();

    @JsonAnySetter
    public void setOther(String key, Object value) {
        others.put(key, value);
    }

    @JsonAnyGetter
    public Map<String, Object> getOthers() {
        return others;
    }

    // Custom helper to return correct price from any naming
    public Double getResolvedPrice() {
        if (price != null) return price;
        if (Price != null) return Price;

        Object otherPrice = others.get("price");
        if (otherPrice instanceof Number) return ((Number) otherPrice).doubleValue();
        if (otherPrice instanceof String) {
            try {
                return Double.parseDouble((String) otherPrice);
            } catch (NumberFormatException e) {
                return null;
            }
        }

        return null;
    }
}

