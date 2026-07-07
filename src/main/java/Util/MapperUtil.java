package Util;

import Com.hibernate.dto.StudentDTO;
import Com.hibernate.entity.Student;
import Com.hibernate.enums.CourseType;
import Com.hibernate.enums.Gender;
import Com.hibernate.enums.Grade;

import java.time.LocalDate;

public class MapperUtil {
    private MapperUtil(){

    }
    public static StudentDTO convertStudentEntityToDto(Student student) {
        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setId(student.getId().toString());
        studentDTO.setFirstName(student.getFirstName());
        studentDTO.setLastName(student.getLastName());
        studentDTO.setGender(String.valueOf(student.getGender()));
        studentDTO.setCity(student.getCity());
        studentDTO.setState(student.getState());
        studentDTO.setMobileNumber(student.getMobileNumber());
        studentDTO.setEmailId(student.getEmailId());
        studentDTO.setCourseId(student.getCourseId());
        studentDTO.setCourseName(student.getCourseName());
        studentDTO.setEnrollment_date(student.getCourseEnrollmentDate());
        studentDTO.setGrade(student.getGrade());
        studentDTO.setCourseType(student.getCourseType());
        return studentDTO;
    }

    public static Student convertStudentDtoToEntity(StudentDTO studentDTO) {
        Student student = new Student();
        //student.setId(UUID.fromString(studentDTO.getId()));
        student.setFirstName(studentDTO.getFirstName());
        student.setLastName(studentDTO.getLastName());
        student.setGender(Gender.valueOf(studentDTO.getGender()));
        student.setCity(studentDTO.getCity());
        student.setState(studentDTO.getState());
        student.setMobileNumber(studentDTO.getMobileNumber());
        student.setEmailId(studentDTO.getEmailId());
        student.setCourseId(studentDTO.getCourseId());
        student.setCourseName(studentDTO.getCourseName());
        student.setCourseEnrollmentDate(studentDTO.getEnrollment_date());
        student.setGrade(studentDTO.getGrade());
        student.setCourseType(studentDTO.getCourseType());
        return student;
    }

}