package com.javatechie.aws.lambda;

import com.javatechie.aws.lambda.domain.Order;
import com.javatechie.aws.lambda.repository.OrderDao;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

@SpringBootApplication
public class SpringbootAwsLambdaApplication {

    private final OrderDao orderDao;

    public SpringbootAwsLambdaApplication(OrderDao orderDao) {
        this.orderDao = orderDao;
    }

    @Bean
    public Supplier<List<Order>> orders() {
        return () -> orderDao.buildOrders();
    }

    @Bean
    public Function<String, List<Order>> findOrderByName() {
        return (input) -> {
            if (input == null || input.trim().isEmpty()) {
                return Collections.emptyList();
            }
            return orderDao.buildOrders().stream()
                    .filter(order -> order.getName().equals(input))
                    .collect(Collectors.toList());
        };
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringbootAwsLambdaApplication.class, args);
    }

}
