package com.team.cinema.payment;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reservations/{reservationId}")
public class PaymentController {
    private final ReservationPaymentService service;

    public PaymentController(ReservationPaymentService service) { this.service = service; }

    public record FareResponse(int adultTotal, int youthTotal, int seatSurcharge, int totalPrice) {}
    public record PaymentResponse(Long paymentId, int amount, String status) {
        static PaymentResponse from(Payment p) { return new PaymentResponse(p.getId(), p.getAmount(), p.getStatus().name()); }
    }

    @GetMapping("/fare")
    public FareResponse fare(@PathVariable Long reservationId) {
        FareBreakdown f = service.quote(reservationId);
        return new FareResponse(f.getAdultTotal(), f.getYouthTotal(), f.getSeatSurcharge(), f.getTotalPrice());
    }

    @PostMapping("/payment")
    public ResponseEntity<PaymentResponse> pay(@PathVariable Long reservationId) {
        return ResponseEntity.status(HttpStatus.CREATED).body(PaymentResponse.from(service.pay(reservationId)));
    }

    @DeleteMapping("/payment")
    public PaymentResponse cancel(@PathVariable Long reservationId) {
        return PaymentResponse.from(service.cancelPayment(reservationId));
    }
}
