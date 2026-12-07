package com.team.cinema.payment;

public class Payment {

    private final Long id;
    private final int amount;
    private PaymentStatus status;

    public Payment(Long id, FareBreakdown fareBreakdown) {
        this.id = id;
        this.amount = fareBreakdown.getTotalPrice();
        this.status = PaymentStatus.COMPLETED;
    }

    public Long getId() {
        return id;
    }

    public int getAmount() {
        return amount;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void cancel() {
        if (status == PaymentStatus.CANCELLED) {
            throw new IllegalStateException("이미 취소된 결제입니다.");
        }

        status = PaymentStatus.CANCELLED;
    }
}