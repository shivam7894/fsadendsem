package com.klef.fsad.exam;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {

    private final EntityManager entityManager;

    public PaymentService(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Transactional
    public Payment insertPayment(Payment payment) {
        entityManager.persist(payment);
        return payment;
    }

    public List<Payment> getAllPayments() {
        String hql = "from Payment";
        return entityManager.createQuery(hql, Payment.class).getResultList();
    }

    public Payment getPaymentById(int id) {
        return entityManager.find(Payment.class, id);
    }

    @Transactional
    public int deletePaymentByIdUsingHQL(int id) {
        String hql = "delete from Payment p where p.id = :pid";
        Query query = entityManager.createQuery(hql);
        query.setParameter("pid", id);
        return query.executeUpdate();
    }
}
