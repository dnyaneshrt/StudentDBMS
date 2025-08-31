package com.codewithdnyaneshwar.StudentDBMSApp.service.impl;

import com.codewithdnyaneshwar.StudentDBMSApp.dto.AddStudentRequestDto;
import com.codewithdnyaneshwar.StudentDBMSApp.dto.StudentDto;
import com.codewithdnyaneshwar.StudentDBMSApp.entity.Student;
import com.codewithdnyaneshwar.StudentDBMSApp.repository.StudentRepository;
import com.codewithdnyaneshwar.StudentDBMSApp.service.StudentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@Service
@Slf4j
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudents() {
        //entity to dto coversion.
        //manually also we can do it. but for big objects its not recommended.

//        return studentRepository.findAll().stream().map(student -> new StudentDto(
//                student.getId(),
//                student.getName(),
//                student.getCourse(),
//                student.getUsername()
//        )).toList();
        return studentRepository.findAll().stream().map(student->modelMapper.map(student, StudentDto.class)).toList();
    }

    @Override
    public StudentDto getStudentById(int id) {
       Student student= studentRepository.findById(id).orElseThrow(()-> new RuntimeException("Student not found with id: "+id));
//        StudentDto studentDto=new StudentDto(
//                student.getId(),
//                student.getName(),
//                student.getCourse(),
//                student.getUsername()
//        );
        return  modelMapper.map(student,StudentDto.class);
    }

    @Override
    public StudentDto createStudent(AddStudentRequestDto addStudentRequestDto) {
     log.debug("Inside create student method of StudentServiceImpl");
      Student student=  modelMapper.map(addStudentRequestDto,Student.class);
      Student saveStudent=  studentRepository.save(student);
      return modelMapper.map(saveStudent,StudentDto.class);
    }

    @Override
    public void deleteStudent(int id) {
        if(studentRepository.existsById(id))
            studentRepository.deleteById(id);
        else
            throw new RuntimeException("student is not present with id:"+id);
    }

    @Override
    public StudentDto updateStudent(int id, AddStudentRequestDto addStudentRequestDto) {
        Student existingStudent= studentRepository.findById(id).orElseThrow(()-> new RuntimeException("Student not found with id: "+id));
        modelMapper.map(addStudentRequestDto, existingStudent);
        Student updatedStudent= studentRepository.save(existingStudent);
        return  modelMapper.map(updatedStudent,StudentDto.class);
    }

    @Override
    public StudentDto updatePartialStudent(int id, Map<String, Object> updates) {
        Student existingStudent= studentRepository.findById(id).orElseThrow(()-> new RuntimeException("Student not found with id: "+id));
        System.out.println(updates.containsKey("name")+":::::"+updates.get("name"));
        if (updates.containsKey("name")) {
            System.out.println("Inside create student method of StudentServiceImpl");
            existingStudent.setName((String) updates.get("name"));
        }
        if (updates.containsKey("course")) {
            existingStudent.setCourse((String) updates.get("course"));
        }
        if (updates.containsKey("username")) {
            existingStudent.setUsername((String) updates.get("username"));
        }
        if (updates.containsKey("password")) {
            existingStudent.setPassword((String) updates.get("password"));
        }
        System.out.println("Inside create student method of StudentServiceImpl after");
        studentRepository.save(existingStudent);
        return modelMapper.map(existingStudent, StudentDto.class);
    }
}
