package com.example.demo;

import com.example.demo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {

    //Even without the query it works because JPA takes care of it
    @Query("select s from Student s where s.name = ?1")
    List<Student> findByName(String name);

}
