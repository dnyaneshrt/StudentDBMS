package com.codewithdnyaneshwar.StudentDBMSApp.repository;

import com.codewithdnyaneshwar.StudentDBMSApp.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository  //optional here
public interface StudentRepository extends JpaRepository<Student,Integer> {
}
