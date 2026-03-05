package com.skill3.main;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;
import com.skill3.entity.Product;
import com.skill3.util.HibernateUtil;

public class HQLDemo {

    public static void main(String[] args){

        Session s=HibernateUtil.getSessionFactory().openSession();

        // Sort ASC
        s.createQuery("FROM Product ORDER BY price",Product.class)
         .list().forEach(System.out::println);

        // Sort DESC
        s.createQuery("FROM Product ORDER BY price DESC",Product.class)
         .list().forEach(System.out::println);

        // Highest quantity
        s.createQuery("FROM Product ORDER BY quantity DESC",Product.class)
         .list().forEach(System.out::Println);

        s.close();
    }
}