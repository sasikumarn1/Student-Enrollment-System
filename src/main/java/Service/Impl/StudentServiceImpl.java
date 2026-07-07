package Service.Impl;

import Com.hibernate.dto.StudentDTO;
import Com.hibernate.entity.Student;
import Com.hibernate.exception.DuplicateStudentException;
import Com.hibernate.exception.StudentNotFoundException;
import Com.hibernate.repository.StudentRepository;
import Com.hibernate.repository.Impl.StudentRepositoryImpl;
import Service.StudentService;
import Util.MapperUtil;
import Service.StudentService;
import Util.MapperUtil;

import java.util.Objects;
import java.util.UUID;

public class StudentServiceImpl implements Service.StudentService {


    private final StudentRepository studentRepository;
    private StudentDTO StudentDTO;

    public StudentServiceImpl() {
        this.studentRepository = new StudentRepositoryImpl();
    }

    @Override
    public void saveStudent(StudentDTO studentDTO) throws DuplicateStudentException {
//		Owner owner=ownerRepository.findOwner(UUID.fromString(ownerDTO.getId()));
//		if(Objects.nonNull(owner)){
//			throw new DuplicateOwnerException("owner already exists");
//		}
        studentRepository.saveStudent(Util.MapperUtil.convertStudentDtoToEntity(StudentDTO));
    }

    @Override
    public StudentDTO findStudent(String studentId) throws StudentNotFoundException {
        Student student = studentRepository.findStudent(UUID.fromString(studentId));
        if (Objects.isNull(student)) {
            throw new StudentNotFoundException("student not found");
        }
        return Util.MapperUtil.convertStudentEntityToDto(student);
    }

    @Override
    public void updateCourseDetails(String studentId, String courseName) throws StudentNotFoundException {
        Student student = studentRepository.findStudent(UUID.fromString(studentId));
        if (Objects.isNull(student)) {
            throw new StudentNotFoundException("student not found");
        }
        studentRepository.updateCourseDetails(UUID.fromString(studentId), courseName);
    }

    @Override
    public void deleteStudent(String studentId) throws StudentNotFoundException {

        Student student = studentRepository.findStudent(UUID.fromString(studentId));
        if (Objects.isNull(student)) {
            throw new StudentNotFoundException("student not found");
        }
        studentRepository.deleteStudent(UUID.fromString(studentId));
    }
}