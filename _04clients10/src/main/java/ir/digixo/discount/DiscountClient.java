package ir.digixo.discount;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@FeignClient("DISCOUNT")
public interface DiscountClient {
     @GetMapping("/api/v1/coupon/{couponName}")
     Discount getDiscount(@PathVariable("couponName") String couponName);
}
//http://DISCOUNT/api/v1/coupon/{couponName}
