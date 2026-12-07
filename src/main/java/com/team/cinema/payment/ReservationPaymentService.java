package com.team.cinema.payment;

import com.team.cinema.seat.domain.Audience;
import com.team.cinema.seat.domain.Reservation;
import com.team.cinema.seat.domain.ReservationStatus;
import com.team.cinema.seat.service.ReservationService;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** 좌석 예약(Reservation)과 요금 계산/결제(PaymentService)를 연결하는 서비스. */
@Service
public class ReservationPaymentService {
    private final ReservationService reservationService;
    private final PriceCalculator priceCalculator;
    private final PaymentService paymentService;
    private final FareConditionResolver conditionResolver;
    private final Map<Long, Long> paymentIdByReservation = new ConcurrentHashMap<>();

    public ReservationPaymentService(ReservationService reservationService,
                                     PriceCalculator priceCalculator,
                                     PaymentService paymentService,
                                     FareConditionResolver conditionResolver) {
        this.reservationService = reservationService;
        this.priceCalculator = priceCalculator;
        this.paymentService = paymentService;
        this.conditionResolver = conditionResolver;
    }

    /** 예약 기준 요금 내역 (결제하지 않고 계산만) */
    public FareBreakdown quote(Long reservationId) {
        return calculate(reservationService.find(reservationId));
    }

    public synchronized Payment pay(Long reservationId) {
        Reservation reservation = reservationService.find(reservationId);
        if (reservation.getStatus() == ReservationStatus.CANCELED)
            throw new IllegalStateException("취소된 예약은 결제할 수 없습니다.");

        Long existing = paymentIdByReservation.get(reservationId);
        if (existing != null && paymentService.findPayment(existing).getStatus() == PaymentStatus.COMPLETED)
            throw new IllegalStateException("이미 결제된 예약입니다.");

        FareConditions c = conditionResolver.resolve(reservation.getScreening());
        Audience audience = reservation.getAudience();
        Payment payment = paymentService.pay(
                audience.getCount(com.team.cinema.seat.domain.AudienceType.ADULT),
                audience.getCount(com.team.cinema.seat.domain.AudienceType.YOUTH),
                c.dayType(), c.timeType(), c.theaterType(),
                reservation.getTotalSurcharge());
        paymentIdByReservation.put(reservationId, payment.getId());
        return payment;
    }

    public synchronized Payment cancelPayment(Long reservationId) {
        Long paymentId = paymentIdByReservation.get(reservationId);
        if (paymentId == null) throw new IllegalStateException("결제 내역이 없습니다.");
        return paymentService.cancelPayment(paymentId);
    }

    private FareBreakdown calculate(Reservation reservation) {
        FareConditions c = conditionResolver.resolve(reservation.getScreening());
        Audience audience = reservation.getAudience();
        return priceCalculator.calculateTotalPrice(
                audience.getCount(com.team.cinema.seat.domain.AudienceType.ADULT),
                audience.getCount(com.team.cinema.seat.domain.AudienceType.YOUTH),
                c.dayType(), c.timeType(), c.theaterType(),
                reservation.getTotalSurcharge());
    }
}
