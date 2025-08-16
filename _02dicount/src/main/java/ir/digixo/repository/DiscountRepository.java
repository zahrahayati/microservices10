package ir.digixo.repository;

import ir.digixo.entity.Discount;
import org.springframework.data.jpa.repository.JpaRepository;

//@Repository
public interface DiscountRepository extends JpaRepository<Discount,Long> {

    //conventionOverConfiguration
    public Discount findByCode(String name);
}
