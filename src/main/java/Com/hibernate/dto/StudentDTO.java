package Com.hibernate.dto;
import Com.hibernate.enums.CourseType;
import Com.hibernate.enums.Grade;
import lombok.Data;

import java.time.LocalDate;


@Data
public class StudentDTO {
    private String id;
    private String firstName;
    private  String lastName;
    private String gender;
    private String city;
    private String state;
    private  String mobileNumber;
    private  String emailId;
    private int courseId;
    private String courseName;
    private LocalDate enrollment_date;
    private CourseType courseType;
    private Grade grade;


}