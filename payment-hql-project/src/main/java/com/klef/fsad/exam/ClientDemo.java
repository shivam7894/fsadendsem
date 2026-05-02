package com.klef.fsad.exam;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ClientDemo implements CommandLineRunner {

    private final EntityManager entityManager;

    public ClientDemo(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    @Transactional
    public void run(String... args) {

        // I. Insert records using persistent objects
        insertIfNotExists(new Payment(101, "Shivam", "2026-05-02", "Success", 2500.00, "UPI"));
        insertIfNotExists(new Payment(102, "Rahul", "2026-05-03", "Pending", 1500.00, "Card"));
        insertIfNotExists(new Payment(103, "Aman", "2026-05-04", "Failed", 3000.00, "Net Banking"));

        System.out.println("Payment records inserted successfully using persistent objects.");

        // II. Delete record based on ID using HQL named parameter
        // This is only demo code. Uncomment if you want to delete automatically on application start.
        // deletePaymentByIdUsingHQL(103);
    }

    private void insertIfNotExists(Payment payment) {
        Payment existingPayment = entityManager.find(Payment.class, payment.getId());
        if (existingPayment == null) {
            entityManager.persist(payment);
        }
    }

    public int deletePaymentByIdUsingHQL(int paymentId) {
        String hql = "delete from Payment p where p.id = :pid";
        Query query = entityManager.createQuery(hql);
        query.setParameter("pid", paymentId);
        int rowsDeleted = query.executeUpdate();
        System.out.println("Rows deleted using HQL named parameter: " + rowsDeleted);
        return rowsDeleted;
    }
}
