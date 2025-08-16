package ir.digixo.repository;

import ir.digixo.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.lang.annotation.Retention;

//@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
}
