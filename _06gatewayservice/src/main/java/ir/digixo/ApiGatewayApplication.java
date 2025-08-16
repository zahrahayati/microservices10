package ir.digixo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

@SpringBootApplication
public class ApiGatewayApplication
{
    public static void main( String[] args )
    {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }


    /*

    @Bean
    public RouteLocator customRoutes(RouteLocatorBuilder builder)
    {
        return builder.routes()
                .route(predicateSpec -> predicateSpec
                        .path("/api/v1/coupon/**")
                        .filters(gatewayFilterSpec -> gatewayFilterSpec
                                .rewritePath("/api/v1/coupon/?(?<remaining>.*)", "/api/v1/coupon/${remaining}")
                                .addResponseHeader("my-header", LocalDateTime.now().toString())
                        )
                        .uri("lb://DISCOUNT")
                )
                .route(predicateSpec -> predicateSpec
                        .path("/api/v1/product/**")
                        .filters(gatewayFilterSpec -> gatewayFilterSpec
                                .rewritePath("/api/v1/product/?(?<remaining>.*)", "/api/v1/product/${remaining}")
                        )
                        .uri("lb://PRODUCT")
                )
                .route(predicateSpec -> predicateSpec
                        .path("/eureka/web")
                        .filters(gatewayFilterSpec -> gatewayFilterSpec.setPath("/"))
                        .uri("http://localhost:8761")
                )
                .route(predicateSpec -> predicateSpec
                        .path("/eureka/**")
                        .uri("http://localhost:8761")
                )
                .build();
    }

     */
}
