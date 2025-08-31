package com.codewithdnyaneshwar.StudentDBMSApp.controller;

import com.codewithdnyaneshwar.StudentDBMSApp.dto.AddStudentRequestDto;
import com.codewithdnyaneshwar.StudentDBMSApp.dto.StudentDto;
import com.codewithdnyaneshwar.StudentDBMSApp.service.StudentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
@Slf4j
public class StudentController {

//    private final StudentRepository studentRepository; //not at all recommended to use repository directly in controller but for simplicity we are doing it here
    private final StudentService studentService;

    @GetMapping("/welcome/{name}")
    public ResponseEntity<String> welcomeUser(@PathVariable String name)
    {
        return ResponseEntity.ok("Welcome to Student DBMS Application: "+name);
    }
    @GetMapping
    public ResponseEntity<List<StudentDto>> getAllStudents()
    {
     return ResponseEntity.ok(studentService.getAllStudents());
    }
    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable int id)
    {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getStudentById(id));
    }

    @PostMapping
    public ResponseEntity<StudentDto> createStudent(@RequestBody AddStudentRequestDto addStudentRequestDto)
    {
     log.debug("Inside create student method of StudentController");
     return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createStudent(addStudentRequestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable int id)
    {
        studentService.deleteStudent(id);
        return  ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable int id,@RequestBody AddStudentRequestDto addStudentRequestDto)
    {
      return ResponseEntity.status(HttpStatus.CREATED).body(studentService.updateStudent(id,addStudentRequestDto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentDto> updatePartialStudent(@PathVariable int id,@RequestBody Map<String,Object> updates)
    {
        return ResponseEntity.ok(studentService.updatePartialStudent(id,updates));
    }
}
