package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class clientDemo {

public static void main(String[] args) {

Configuration cfg = new Configuration();
cfg.configure("hibernate.cfg.xml");

SessionFactory sf = cfg.buildSessionFactory();
Session session = sf.openSession();

Transaction tx = session.beginTransaction();

Ticket t = new Ticket();

t.setName("Abhi");
t.setDate("11-03-2026");
t.setStatus("Open");

session.save(t);

tx.commit();

session.close();
sf.close();

System.out.println("Record Inserted Successfully");

}

}