package util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import model.Address;
import model.Course;
import model.Department;
import model.IDCard;
import model.Student;

public class HibernateUtil {

    private static SessionFactory factory;

    static {
        try {
            factory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .addAnnotatedClass(Student.class)
                    .addAnnotatedClass(Course.class)
                    .addAnnotatedClass(Department.class)
                    .addAnnotatedClass(IDCard.class)
                    .addAnnotatedClass(Address.class)
                    .buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("Initial SessionFactory creation failed." + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return factory;
    }
}