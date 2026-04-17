package org.learning;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {

        Alien a1 = new Alien();
        a1.setAid(103);
        a1.setTech("Salesforce");
        a1.setAname("Harsh");

        Configuration config = new Configuration();
        config.addAnnotatedClass(Alien.class);
        config.configure("hibernate.cfg.xml");

        SessionFactory factory = config.buildSessionFactory();
        Session session = factory.openSession();

        Transaction transaction = session.beginTransaction();

//        session.persist(a1);


//        Alien a1 = session.find(Alien.class, 102);
//        Alien a2 = session.byId(Alien.class).load(102);
//        System.out.println(a1);
//        System.out.println(a2);


//        session.merge(a1);

        Alien tobeDeleted = session.find(Alien.class, 102);
        session.remove(tobeDeleted);


        transaction.commit();

        session.close();
        factory.close();

    }
}