package com.xworkz.product.products;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor



public class Product {

    private int id;
    private String name;
    private String type;
    private String manufacturedDate;
    private String manufacturer;
    private double costPerItem;
    private double discount;
    private int quantity;
    private double warranty;





}
