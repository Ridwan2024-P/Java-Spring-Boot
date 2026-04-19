package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class Api {
    @GetMapping("/API")
    public List<Student> getStudent(){
       Student student = new Student(1,"Ridwan",3.75);
       Student student1 = new Student(1,"Ridwan",3.75);
       Student student2 = new Student(1,"Ridwan",3.75);
       Student student3 = new Student(1,"Ridwan",3.75);
       Student student4 = new Student(1,"Ridwan",3.75);
        return Arrays.asList(student,student1,student2,student3,student4);
    }

    @GetMapping("/API/{id}")
    public Student getStudentByID(@PathVariable int id){
        return new Student(id,"Ridwan",3.75);
    }


}
