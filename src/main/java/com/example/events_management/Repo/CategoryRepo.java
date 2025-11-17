package com.example.events_management.Repo;

import com.example.events_management.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepo extends JpaRepository<Category, Integer> {

  Optional<Category> findById(Integer id);
}
