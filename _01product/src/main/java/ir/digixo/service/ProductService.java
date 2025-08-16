package ir.digixo.service;


import ir.digixo.discount.Discount;
import ir.digixo.discount.DiscountClient;
import ir.digixo.entity.Product;
import ir.digixo.notification.NotificationClient;
import ir.digixo.notification.NotificationRequest;
import ir.digixo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;

@Service
public class ProductService {

    //DI   CDI
    @Autowired
    private ProductRepository productRepository;

/*    @Autowired
    private RestTemplate restTemplate;*/


    @Autowired
    private DiscountClient discountClient;

    @Autowired
    private NotificationClient notificationClient;



    public Product create(Product product)
    {
//dto
      //  Discount discount = restTemplate.getForObject("http://localhost:8081/api/v1/coupon/{couponName}", Discount.class, product.getCouponName());
      //  Discount discount = restTemplate.getForObject("http://DISCOUNT/api/v1/coupon/{couponName}", Discount.class, product.getCouponName());

        Discount discount = discountClient.getDiscount(product.getCouponName());
        BigDecimal subtract = new BigDecimal("100").subtract(discount.getDiscount());
        product.setPrice(subtract.multiply(product.getPrice()).divide(new BigDecimal("100")));

        Product saveProduct = productRepository.save(product);

        //todo: send notification
        notificationClient.sendNotification(new NotificationRequest(saveProduct.getId(), String.format("product with id %s saved",saveProduct.getId())));
        return saveProduct;
    }
}
