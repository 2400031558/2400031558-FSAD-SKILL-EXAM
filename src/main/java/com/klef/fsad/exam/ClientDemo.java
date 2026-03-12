package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo
{

 public static void main(String[] args)
 {

  Configuration cfg = new Configuration();

  cfg.configure("resources/hibernate.cfg.xml");

  SessionFactory sf = cfg.buildSessionFactory();

  Session session = sf.openSession();

  Transaction tx = session.beginTransaction();

  Movie m = new Movie("RRR","Released",new Date());

  session.save(m);

  tx.commit();

  System.out.println("Movie Inserted Successfully");



  session.beginTransaction();

  Query q = session.createQuery(
      "update Movie set name=?1, status=?2 where id=?3"
  );

  q.setParameter(1,"Pushpa");
  q.setParameter(2,"Upcoming");
  q.setParameter(3,1);

  int n = q.executeUpdate();

  session.getTransaction().commit();

  System.out.println("Records Updated : "+n);

  session.close();

  sf.close();

 }

}