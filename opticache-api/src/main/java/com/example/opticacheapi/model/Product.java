package com.example.opticacheapi.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "products", indexes = {
        // This is the key for database performance: an index on the 'category' column.
        @Index(name = "idx_category", columnList = "category")
})
public class Product implements Serializable {

    // Serializable is required for objects to be cached in Redis.
    private static final long serialVersionUID = 7156526077883281623L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;
    private double price;
}
