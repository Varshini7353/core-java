package com.xworkz.product;

import com.xworkz.product.products.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductRunner {

    public static void main(String[] args) {


        List<Product> products = new ArrayList<>();

        products.add(new Product(1, "laptop", "electronics", "2026-01-15", "dell", 55000, 10, 20, 2));
        products.add(new Product(2, "mobile", "electronics", "2026-02-10", "samsung", 25000, 5, 15, 1));
        products.add(new Product(3, "keyboard", "electronics", "2026-01-20", "logitech", 1500, 10, 40, 1));
        products.add(new Product(4, "mouse", "electronics", "2026-03-05", "hp", 800, 5, 50, 1));
        products.add(new Product(5, "monitor", "electronics", "2026-02-18", "lg", 12000, 8, 18, 3));
        products.add(new Product(6, "headphones", "electronics", "2026-04-01", "boat", 2000, 15, 35, 1));
        products.add(new Product(7, "tablet", "electronics", "2026-03-12", "lenovo", 18000, 10, 12, 1));
        products.add(new Product(8, "printer", "electronics", "2026-01-25", "canon", 9000, 7, 10, 2));
        products.add(new Product(9, "smart watch", "electronics", "2026-04-10", "noise", 3500, 12, 25, 1));
        products.add(new Product(10, "power bank", "electronics", "2026-02-22", "mi", 1800, 5, 30, 0.5));

        products.add(new Product(11, "refrigerator", "home appliance", "2026-01-10", "whirlpool", 32000, 10, 8, 5));
        products.add(new Product(12, "washing machine", "home appliance", "2026-02-15", "lg", 28000, 8, 10, 5));
        products.add(new Product(13, "microwave", "home appliance", "2026-03-01", "samsung", 11000, 10, 14, 2));
        products.add(new Product(14, "mixer grinder", "home appliance", "2026-02-05", "prestige", 4500, 5, 20, 2));
        products.add(new Product(15, "ceiling fan", "home appliance", "2026-01-28", "crompton", 2500, 8, 30, 2));
        products.add(new Product(16, "electric iron", "home appliance", "2026-04-12", "philips", 1800, 10, 22, 2));
        products.add(new Product(17, "vacuum cleaner", "home appliance", "2026-03-18", "eureka forbes", 7500, 12, 9, 2));
        products.add(new Product(18, "air conditioner", "home appliance", "2026-02-20", "voltas", 38000, 10, 7, 5));
        products.add(new Product(19, "television", "home appliance", "2026-01-30", "sony", 45000, 15, 6, 3));
        products.add(new Product(20, "water purifier", "home appliance", "2026-03-25", "kent", 14000, 8, 11, 1));

        products.add(new Product(21, "t-shirt", "fashion", "2026-01-12", "puma", 999, 10, 50, 0));
        products.add(new Product(22, "jeans", "fashion", "2026-02-08", "levis", 2499, 15, 30, 0));
        products.add(new Product(23, "running shoes", "fashion", "2026-03-14", "nike", 4500, 10, 18, 0.5));
        products.add(new Product(24, "wrist watch", "fashion", "2026-04-05", "titan", 3200, 12, 20, 2));
        products.add(new Product(25, "backpack", "fashion", "2026-02-25", "wildcraft", 1800, 8, 25, 1));
        products.add(new Product(26, "jacket", "fashion", "2026-01-18", "adidas", 3500, 15, 12, 0));
        products.add(new Product(27, "sunglasses", "fashion", "2026-03-08", "ray-ban", 6500, 5, 10, 1));
        products.add(new Product(28, "wallet", "fashion", "2026-04-15", "fossil", 2200, 10, 16, 1));
        products.add(new Product(29, "belt", "fashion", "2026-02-12", "woodland", 1200, 5, 24, 0));
        products.add(new Product(30, "cap", "fashion", "2026-03-20", "puma", 700, 10, 40, 0));

        products.add(new Product(31, "cricket bat", "sports", "2026-01-22", "sg", 2500, 10, 15, 0.5));
        products.add(new Product(32, "football", "sports", "2026-02-17", "nivia", 1200, 5, 25, 0));
        products.add(new Product(33, "basketball", "sports", "2026-03-11", "spalding", 2200, 8, 12, 0.5));
        products.add(new Product(34, "dumbbells", "sports", "2026-04-02", "kore", 1800, 10, 20, 1));
        products.add(new Product(35, "yoga mat", "sports", "2026-01-26", "boldfit", 900, 5, 35, 0.5));
        products.add(new Product(36, "treadmill", "sports", "2026-02-28", "powermax", 35000, 12, 5, 2));
        products.add(new Product(37, "badminton racket", "sports", "2026-03-16", "yonex", 2800, 10, 14, 1));
        products.add(new Product(38, "bicycle", "sports", "2026-04-08", "hero", 12000, 8, 9, 2));
        products.add(new Product(39, "helmet", "sports", "2026-01-14", "vega", 1500, 5, 28, 1));
        products.add(new Product(40, "skipping rope", "sports", "2026-02-06", "decathlon", 450, 10, 45, 0.5));

        products.add(new Product(41, "refrigerator stand", "home appliance", "2026-05-10", "croma", 1800, 10, 12, 1));
        products.add(new Product(42, "gaming mouse", "electronics", "2026-05-12", "razer", 3500, 15, 20, 2));
        products.add(new Product(43, "sports shoes", "fashion", "2026-05-15", "reebok", 4000, 12, 18, 1));
        products.add(new Product(44, "cricket helmet", "sports", "2026-05-18", "shrey", 2800, 8, 10, 1));


        for(Product product:products){
            System.out.println(product);
        }

        System.out.println("-------------------------------------");
        for (Product product : products) {
            System.out.println(product.getName());
        }

        System.out.println("-------------------------------------");
        for (Product product : products) {
            if (product.getDiscount() > 10) {
                System.out.println(product);
            }
        }

        System.out.println("-----------------------------------------");
        for (Product product : products) {
            if (product.getWarranty() < 3) {
                System.out.println(product);
            }
        }

        System.out.println("-------------------------------------");
        for (Product product : products) {
            if (product.getQuantity() > 5) {
                System.out.println(product);
            }
        }

        System.out.println("-------------------------------------");
        for (Product product : products) {
            System.out.println(product.getManufacturer());
        }


        System.out.println("-----------------------------------");
        Product minDiscount = products.get(0);
        for (Product product : products) {
            if (product.getDiscount() < minDiscount.getDiscount()) {
                minDiscount = product;
            }
        }
        System.out.println("Product with minimum discount:");
        System.out.println(minDiscount);


        System.out.println("-------------------------------");
        Product maxCost = products.get(0);
        for (Product product : products) {
            if (product.getCostPerItem() > maxCost.getCostPerItem()) {
                maxCost = product;
            }
        }
        System.out.println("Product with maximum cost per item:");
        System.out.println(maxCost);

        System.out.println("--------------------------------------");

    }
}
