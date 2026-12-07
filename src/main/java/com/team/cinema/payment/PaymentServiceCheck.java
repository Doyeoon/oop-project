package com.team.cinema.payment;

public class PaymentServiceCheck {

    public static void main(String[] args) {

        PriceCalculator calculator = new PriceCalculator();

        PaymentRepository repository =
                new InMemoryPaymentRepository();

        PaymentService service = new PaymentService(
                calculator,
                repository
        );

        Payment payment = service.pay(
                2,
                1,
                DayType.WEEKDAY,
                TimeType.NORMAL,
                TheaterType.NORMAL_2D,
                3000
        );

        System.out.println("결제 ID: " + payment.getId());
        System.out.println("결제 금액: " + payment.getAmount() + "원");
        System.out.println("결제 상태: " + payment.getStatus());

        Payment found = service.findPayment(payment.getId());

        System.out.println(
                "조회한 결제 금액: " + found.getAmount() + "원"
        );

        Payment cancelled = service.cancelPayment(payment.getId());

        System.out.println("취소 후 상태: " + cancelled.getStatus());
    }
}