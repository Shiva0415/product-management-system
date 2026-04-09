package com.shiva.ecom_proj.repo;

import com.shiva.ecom_proj.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestMapping;

@Repository
// Integer -> type of PK
/*
Spring automatically gives you methods like:
save()
findById()
findAll()
deleteById()
count()
*/

public interface ProductRepo extends JpaRepository<Product, Integer> {
    // auto-generated code
}
