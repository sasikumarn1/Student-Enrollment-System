package Com.hibernate.repository;


import Com.hibernate.entity.Student;


import java.util.UUID;

public interface StudentRepository  {


    void saveStudent(Student student);

    Student findStudent(UUID studentId);

    void updateCourseDetails(UUID studentId, String courseName);

    void deleteStudent(UUID studentId);

}