package com.team.cinema.payment;

public class PaymentService {

    private final PriceCalculator priceCalculator;
    private final PaymentRepository paymentRepository;

    public PaymentService(
            PriceCalculator priceCalculator,
            PaymentRepository paymentRepository
    ) {
        this.priceCalculator = priceCalculator;
        this.paymentRepository = paymentRepository;
    }

    public Payment pay(
            int adultCount,
            int youthCount,
            DayType dayType,
            TimeType timeType,
            TheaterType theaterType,
            int seatSurcharge
    ) {

        FareBreakdown fareBreakdown =
                priceCalculator.calculateTotalPrice(
                        adultCount,
                        youthCount,
                        dayType,
                        timeType,
                        theaterType,
                        seatSurcharge
                );

        Long paymentId = paymentRepository.nextId();

        Payment payment = new Payment(paymentId, fareBreakdown);

        paymentRepository.save(payment);

        return payment;
    }

    public Payment findPayment(Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "결제 정보를 찾을 수 없습니다."
                        ));
    }

    public Payment cancelPayment(Long id) {
        Payment payment = findPayment(id);

        payment.cancel();

        paymentRepository.save(payment);

        return payment;
    }
}