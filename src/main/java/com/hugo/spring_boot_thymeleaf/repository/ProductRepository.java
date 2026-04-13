package com.hugo.spring_boot_thymeleaf.repository;

import com.hugo.spring_boot_thymeleaf.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
