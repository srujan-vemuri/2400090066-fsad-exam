package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo
{
    public static void main(String[] args)
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        // Insert record
        Department d = new Department();
        d.setName("CSE");
        d.setDescription("Computer Science");
        d.setDate(new Date());
        d.setStatus("Active");

        session.save(d);

        // Delete record by ID
        Department dep = session.get(Department.class,1);
        if(dep != null)
        {
            session.delete(dep);
        }

        tx.commit();
        session.close();
        sf.close();
    }
}