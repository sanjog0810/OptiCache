package com.example.opticacheapi.config;


import com.example.opticacheapi.model.Product;
import com.example.opticacheapi.repository.ProductRepository;
import com.github.javafaker.Faker;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Slf4j
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        // Only seed data if the database is empty
        if (productRepository.count() == 0) {
            Faker faker = new Faker();
            List<Product> products = new ArrayList<>();
            log.info("Database is empty. Seeding with 5,000 products...");

            for (int i = 0; i < 5000; i++) {
                String category = faker.commerce().department();
                String name = faker.commerce().productName();
                double price = Double.parseDouble(faker.commerce().price(10.00, 1000.00));
                products.add(new Product(null, name, category, price));
            }

            productRepository.saveAll(products);
            log.info("Finished seeding data.");
        } else {
            log.info("Database is not empty. Skipping data seeding.");
        }
    }
}
