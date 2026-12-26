package com.amar.challenge.day13;

import com.amar.challenge.hibernate.HibernateSupport;
import org.hibernate.*;
import java.math.BigDecimal;

public class EmployeeMappingApp {
    public static void main(String[] args) {
        try (SessionFactory factory=HibernateSupport.factory(Employee.class);
             Session session=factory.openSession()) {
            Transaction tx=session.beginTransaction();
            try {
                Employee employee=new Employee("Aarav",new BigDecimal("50000.00"));
                session.persist(employee);
                tx.commit();
                System.out.println("Employee mapped and saved: "+employee);
                session.clear();
                System.out.println("Read: "+session.get(Employee.class,employee.getId()));
            } catch (RuntimeException ex) {
                if (tx.isActive()) tx.rollback();
                throw ex;
            }
        }
    }
}
