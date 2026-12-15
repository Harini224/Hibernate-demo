package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Student student;
//                = new Student();
//        student.setId(1);
//        student.setName("Harini");
//        student.setAge(24);

        SessionFactory sessionFactory =  new Configuration()
                .addAnnotatedClass(org.example.Student.class)
                .configure()
                .buildSessionFactory();          // cfg.buildSessionFactory();

        Session session = sessionFactory.openSession();

        student = session.find(Student.class,2);

        Transaction transaction = session.beginTransaction();

        session.remove(student);

//      session.merge(student); // for updating a column using a object

        transaction.commit();

        session.close();
        sessionFactory.close();

        System.out.println(student);
    }
}