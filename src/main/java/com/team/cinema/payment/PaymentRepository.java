package com.team.cinema.payment;

import java.util.Optional;

public interface PaymentRepository {

    void save(Payment payment);

    Optional<Payment> findById(Long id);

    Long nextId();
}