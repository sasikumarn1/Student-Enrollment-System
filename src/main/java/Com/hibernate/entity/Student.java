package Com.hibernate.entity;

import Com.hibernate.enums.CourseType;
import Com.hibernate.enums.Gender;
import Com.hibernate.enums.Grade;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Entity
@Table(name="student_table")
public class Student {
    @GeneratedValue(strategy = GenerationType.UUID)
    @Id
    private UUID id;

    @Column(name="first_name",nullable = false)
    private String firstName;

    @Column(name="last_name",nullable = false)
    private String lastName;

    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
    private Gender gender;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String state;

    @Column(name="mobile_number",nullable = false,unique = true,length = 10)
    private String mobileNumber;
    @Column(name="email_id",nullable = false)
    private String emailId;
    @Column(name="course_id",nullable = false)
    private int courseId;
    @Column(name="course_name",nullable = false)
    private String courseName;
    @Column(nullable = false)
    private LocalDate courseEnrollmentDate;

    @Enumerated(value=EnumType.STRING)
    @Column(nullable = false)
    private Grade Grade;
    @Column(nullable = false)
    private CourseType courseType;
}