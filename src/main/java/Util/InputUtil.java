package Util;

import Com.hibernate.dto.StudentDTO;
import Com.hibernate.enums.CourseType;
import Com.hibernate.enums.Gender;
import Com.hibernate.enums.Grade;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Scanner;

public class InputUtil {



    public static int acceptMenuOption(Scanner sc) {
        System.out.println("Press 1 to add new student.");
        System.out.println("Press 2 to fetch student details.");
        System.out.println("Press 3 to update course details of student.");
        System.out.println("Press 4 to delete student details.");
        int menuOption = sc.nextInt();
        if (menuOption == 1 || menuOption == 2 || menuOption == 3 || menuOption == 4) {
            return menuOption;
        } else {
            return acceptMenuOption(sc);
        }
    }

    public static boolean wantToContinue(Scanner sc) {
        System.out.println("Press Y to continue and N to exit.");
        char choice = sc.next().toUpperCase().charAt(0);
        return 'Y' == choice;
    }

    public static StudentDTO acceptStudentDetailsToSave(Scanner sc) {
//		System.out.println("Enter id of student:");
//		int id = sc.nextInt();
        System.out.println("Enter first name of student:");
        String firstName = sc.next();
        System.out.println("Enter last name of student:");
        String lastName = sc.next();
        System.out.println("Enter gender of student:" + Arrays.asList(Gender.values()).toString());
        String gender = sc.next().toUpperCase();
        System.out.println("Enter city of student:");
        String city = sc.next();
        System.out.println("Enter state of student:");
        String state = sc.next();
        System.out.println("Enter mobile number of student:");
        String mobileNumber = sc.next();
        System.out.println("Enter email id of student:");
        String emailId = sc.next();
        System.out.println("Enter id of course:");
        int courseId = sc.nextInt();
        System.out.println("Enter name of course:");
        String courseName = sc.next();
        System.out.println("Enter courseEnrollmentDate (dd-MM-yyyy):");
        String courseEnrollmentDate = sc.next();
        System.out.println("Enter grade of student:" + Arrays.asList(Grade.values()));
        String grade = sc.next().toUpperCase();
        System.out.println("Enter course type :" + Arrays.asList(CourseType.values()));
        String courseType = sc.next().toUpperCase();
        try {
            StudentDTO studentDTO = new StudentDTO();
            //studentDTO.setId(id);
            studentDTO.setFirstName(firstName);
            studentDTO.setLastName(lastName);
            studentDTO.setGender(String.valueOf(Gender.valueOf(gender)));
            studentDTO.setCity(city);
            studentDTO.setState(state);
            studentDTO.setMobileNumber(mobileNumber);
            studentDTO.setEmailId(emailId);
            studentDTO.setCourseId(courseId);
            studentDTO.setCourseName(courseName);
            studentDTO.setEnrollment_date(convertStringToDate(courseEnrollmentDate));
            studentDTO.setGrade(Grade.valueOf(grade));
            studentDTO.setCourseType(CourseType.valueOf(courseType));
            return studentDTO;
        } catch (Exception exception) {
            System.out.println(exception.getMessage());
            return acceptStudentDetailsToSave(sc);
        }
    }

    private static LocalDate convertStringToDate(String courseEnrollmentDate) {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return LocalDate.parse(courseEnrollmentDate, format);
    }

    public static String acceptStudentIdToOperate(Scanner sc) {
        System.out.println("Enter id of student:");
        return sc.next();
    }

    public static String acceptCourseDetailsToUpdate(Scanner scanner) {
        System.out.println("Enter updated name of course:");
        return scanner.next();
    }

}