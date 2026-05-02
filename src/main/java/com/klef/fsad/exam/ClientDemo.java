package com.klef.fsad.exam;

import java.time.LocalDate;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {
        SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();

        try {
            insertInvoice(sessionFactory);
            viewAllInvoices(sessionFactory);
        } finally {
            sessionFactory.close();
        }
    }

    private static void insertInvoice(SessionFactory sessionFactory) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        Invoice firstInvoice = new Invoice(
                "Laptop Purchase",
                LocalDate.now(),
                "PAID",
                65000.00,
                "KLEF College");

        Invoice secondInvoice = new Invoice(
                "Lab Equipment",
                LocalDate.now().minusDays(1),
                "PENDING",
                18500.00,
                "FSAD Department");

        session.persist(firstInvoice);
        session.persist(secondInvoice);
        transaction.commit();
        session.close();

        System.out.println("Inserted invoice: " + firstInvoice.getId());
        System.out.println("Inserted invoice: " + secondInvoice.getId());
    }

    private static void viewAllInvoices(SessionFactory sessionFactory) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        Query<Invoice> query = session.createQuery(
                "select i from Invoice i order by i.id",
                Invoice.class);

        List<Invoice> invoices = query.getResultList();
        for (Invoice invoice : invoices) {
            System.out.println(invoice);
        }

        transaction.commit();
        session.close();
    }
}