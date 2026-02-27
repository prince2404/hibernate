package com.prince.dao;

import com.prince.model.Student;
import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;

public class StudentDaoImpl implements StudentDao {
    private static final SessionFactory factory = new Configuration().configure().buildSessionFactory();

    @Override
    public void saveAll(ArrayList<Student> students){
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        int batch_size = 20;

        for(int i = 0; i < students.size(); i++){
            session.persist(students.get(i));
            if((i+1) % batch_size == 0){
                session.flush();
                session.clear();
            }
        }
        tx.commit();
        session.close();
    }

    @Override
    public Student findById(int rollno){
        Session session = factory.openSession();
        Student s = session.find(Student.class, rollno);
        session.close();
        return s;
    }
}
