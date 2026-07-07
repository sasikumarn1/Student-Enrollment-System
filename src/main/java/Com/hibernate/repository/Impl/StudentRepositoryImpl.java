package Com.hibernate.repository.Impl;

import Com.hibernate.config.DatabaseConfig;

import Com.hibernate.entity.Student;
import Com.hibernate.repository.StudentRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.UUID;

public class StudentRepositoryImpl  implements StudentRepository {

    private static final SessionFactory sessionFactory=
            DatabaseConfig.getSessionFactory();



    @Override
    public void saveStudent(Student student) {
        try(Session session = sessionFactory.openSession()){
            session.beginTransaction();
            session.persist(student);
            session.getTransaction().commit();
        }
    }

    @Override
    public Student findStudent(UUID studentId) {
        try(Session session = sessionFactory.openSession()) {
            return session.find(Student.class,studentId);
        }
    }



    @Override
    public void updateCourseDetails(UUID studentId, String courseName) {
        try(Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            Student student=session.find(Student.class,studentId);
            student.setCourseName(courseName);
            session.merge(student);
            session.getTransaction().commit();
        }
    }

    @Override
    public void deleteStudent(UUID studentId) {
        try(Session session = sessionFactory.openSession()) {

            Student student = session.find(Student.class, studentId);
            session.remove(student);
            session.getTransaction().commit();
        }
    }
}