package ir.digixo.controller;


import ir.digixo.entity.Discount;
import ir.digixo.repository.DiscountRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/coupon")
public class DiscountController {


    @Autowired
    private DiscountRepository discountRepository;

    @PostMapping
    public Discount createDiscount(@RequestBody Discount discount)
    {
        return discountRepository.save(discount);
    }


    @GetMapping("/{couponName}")
    public Discount getDiscount(@PathVariable("couponName") String couponName)
    {
        Discount byCode = discountRepository.findByCode(couponName);
        return byCode;
    }
}
