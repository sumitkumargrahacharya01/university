package dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import model.Student;
import util.HibernateUtil;

import java.util.List;

public class StudentDAO {

    public void saveStudent(Student s) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(s);
            tx.commit();
        } catch (Exception e) {
            // Let Hibernate/servlet container show the real root cause
            throw e;
        }
    }

    public void updateStudent(Student s) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(s);
            tx.commit();
        } catch (Exception e) {
            throw e;
        }
    }

    public void deleteStudent(Student s) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.delete(s);
            tx.commit();
        } catch (Exception e) {
            throw e;
        }
    }

    public List<Student> getAllStudents() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Student> q = session.createQuery("from Student", Student.class);
            return q.list();
        }
    }
}
