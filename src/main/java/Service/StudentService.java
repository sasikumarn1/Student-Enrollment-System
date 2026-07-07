package Service;


import Com.hibernate.dto.StudentDTO;
import Com.hibernate.exception.DuplicateStudentException;
import Com.hibernate.exception.StudentNotFoundException;

public interface StudentService {
    void saveStudent(StudentDTO studentDTO) throws DuplicateStudentException;

    StudentDTO findStudent(String studentId) throws StudentNotFoundException;

    void updateCourseDetails(String ownerId, String courseName) throws StudentNotFoundException;

    void deleteStudent(String studentId) throws StudentNotFoundException;

}