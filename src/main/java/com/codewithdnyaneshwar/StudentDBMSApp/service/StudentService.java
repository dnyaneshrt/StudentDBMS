package com.codewithdnyaneshwar.StudentDBMSApp.service;

import com.codewithdnyaneshwar.StudentDBMSApp.dto.AddStudentRequestDto;
import com.codewithdnyaneshwar.StudentDBMSApp.dto.StudentDto;

import java.util.List;
import java.util.Map;


public interface StudentService {

    List<StudentDto> getAllStudents();

    StudentDto getStudentById(int id);

    StudentDto createStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteStudent(int id);


    StudentDto updateStudent(int id, AddStudentRequestDto addStudentRequestDto);

    StudentDto updatePartialStudent(int id, Map<String, Object> updates);
}
