package com.ep.payments.repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.osgi.service.component.annotations.Component;

import com.ep.payments.repository.model.PaymentEntity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;


@Component(service = PaymentRepository.class)
public class PaymentRepository {

	private EntityManagerFactory emf;
    private  EntityManager em;

    public void PaymentRepositoryImpl() {
        
        this.emf = Persistence.createEntityManagerFactory("paymentPU");
        this.em = emf.createEntityManager();
    }
    
    
    public PaymentEntity insertPayment(String user, double amount) {
    	PaymentEntity payment = PaymentEntity.builder()
    			.reference("REF-" + System.currentTimeMillis())
    			.currency("USD")
    			.paymentDate(LocalDateTime.now())
    			.amount(new BigDecimal(amount))
    			.status("PENDING")
    			.build();
		
		em.getTransaction().begin();
		em.persist(payment);
		em.getTransaction().commit();
		
		return payment;
	}
	

}
