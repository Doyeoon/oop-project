package com.team.cinema.payment;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** 요금 파트의 순수 Java 클래스들을 Spring Bean 으로 등록한다. (요금 클래스 코드는 수정하지 않음) */
@Configuration
public class PaymentConfig {
    @Bean PriceCalculator priceCalculator() { return new PriceCalculator(); }
    @Bean PaymentRepository paymentRepository() { return new InMemoryPaymentRepository(); }
    @Bean PaymentService paymentService(PriceCalculator calculator, PaymentRepository repository) {
        return new PaymentService(calculator, repository);
    }
}
