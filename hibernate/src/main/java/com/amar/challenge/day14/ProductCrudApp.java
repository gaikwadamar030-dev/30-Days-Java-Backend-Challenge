package com.amar.challenge.day14;

import com.amar.challenge.hibernate.HibernateSupport;
import org.hibernate.*;
import java.math.BigDecimal;

public class ProductCrudApp {
    public static void main(String[] args) {
        try (SessionFactory factory=HibernateSupport.factory(Product.class);
             Session session=factory.openSession()) {
            Transaction tx=session.beginTransaction();
            try {
                Product product=new Product("Java Keyboard",new BigDecimal("2000.00"));
                session.persist(product);
                session.flush();
                Long id=product.getId();
                System.out.println("CREATE: "+product);
                session.clear();
                Product p=session.get(Product.class,id);
                System.out.println("READ: "+p);
                p.setPrice(new BigDecimal("2500.00"));
                session.flush();
                System.out.println("UPDATE: "+p);
                session.createQuery("from Product order by id",Product.class).list().forEach(System.out::println);
                session.remove(p);
                tx.commit();
                System.out.println("DELETE: Product "+id+" removed. Transaction committed.");
            } catch (RuntimeException ex) {
                if (tx.isActive()) tx.rollback();
                throw ex;
            }
        }
    }
}
