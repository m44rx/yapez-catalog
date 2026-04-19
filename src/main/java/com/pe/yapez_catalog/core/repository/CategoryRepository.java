package com.pe.yapez_catalog.core.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pe.yapez_catalog.domain.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {

}
