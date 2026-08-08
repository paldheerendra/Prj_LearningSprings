package com.web.sb.SimpleWebApp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    @Id
    private int id;
    private String name;
    private double price;

   /* public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;

    }*/
}
