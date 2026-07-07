package Main;

import Com.hibernate.dto.StudentDTO;
import Service.StudentService;
import Service.Impl.StudentServiceImpl;
import Util.InputUtil;
import Service.Impl.StudentServiceImpl;
import Service.StudentService;
import Util.InputUtil;


import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        App app = new App();
        app.run();
    }

    public void run() {
        Service.StudentService studentService = new Service.Impl.StudentServiceImpl();
        try (Scanner sc = new Scanner(System.in)) {
            do {
                System.out.println("Welcome to Student Enrollment Data");
                int menuOption = Util.InputUtil.acceptMenuOption(sc);
                switch (menuOption) {
                    case 1:
                        StudentDTO studentDTO = Util.InputUtil.acceptStudentDetailsToSave(sc);
                        studentService.saveStudent(studentDTO);
                        System.out.println("Student has been saved successfully.");
                        break;
                    case 2:
                        String studentId = Util.InputUtil.acceptStudentIdToOperate(sc);
                        studentDTO = studentService.findStudent(studentId);
                        System.out.println("Student has been fetched successfully.");
                        System.out.println(studentDTO);
                        break;
                    case 3:
                        studentId = Util.InputUtil.acceptStudentIdToOperate(sc);
                        String courseName = Util.InputUtil.acceptCourseDetailsToUpdate(sc);
                        studentService.updateCourseDetails(studentId, courseName);
                        System.out.println("course details of student have been updated successfully.");
                        break;
                    case 4:
                        studentId = Util.InputUtil.acceptStudentIdToOperate(sc);
                        studentService.deleteStudent(studentId);
                        System.out.println("Student has been deleted successfully.");
                        break;
                    default:
                        System.out.println("Invalid option entered.");
                }
            } while (Util.InputUtil.wantToContinue(sc));

        } catch (Exception exception) {
            System.out.println(exception.getMessage());
        }
    }
}