package com.ecommerce.productservice;

import com.ecommerce.productservice.entity.ProductEntity;
import com.ecommerce.productservice.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;
import java.util.List;

@SpringBootApplication
public class ProductServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner seedProducts(ProductRepository productRepository) {
        return args -> {
            if (productRepository.count() == 0) {
                productRepository.saveAll(List.of(
                        new ProductEntity(null, "Laptop Gaming Pro", "WH-LAP-001", new BigDecimal("18000000"), new BigDecimal("25000000"), 15),
                        new ProductEntity(null, "Ban phim co RGB", "WH-KEY-002", new BigDecimal("900000"), new BigDecimal("1500000"), 40)
                ));
            }
        };
    }
}
