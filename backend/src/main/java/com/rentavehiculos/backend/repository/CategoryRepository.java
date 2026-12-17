package com.rentavehiculos.backend.repository;

import com.rentavehiculos.backend.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}