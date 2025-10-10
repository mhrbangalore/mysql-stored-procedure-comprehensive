package com.mohan.mysql_stored_procedure_practice.repository;

import com.mohan.mysql_stored_procedure_practice.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
