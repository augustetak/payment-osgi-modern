package com.ep.payments.service;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import com.ep.payments.api.PaymentService;
import com.ep.payments.repository.PaymentRepository;

@Component(service = PaymentService.class)
public class PaymentServiceImpl implements PaymentService {

    @Reference
    PaymentRepository repo;

    @Override
    public String pay(String user, double amount) {
        repo.insertPayment(user, amount);
        return "Processed " + amount + " for " + user;
    }
}
