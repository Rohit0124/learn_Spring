package com.springPackage.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.springPackage.Model.Student;
import com.springPackage.Service.StudentService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // POST – save student
    @PostMapping
    public Student saveStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
        
    }  

    // GET – list students
    @GetMapping
    public List<Student> getStudents() {
        return studentService.getAllStudents();
    }
    
 // DELETE STUDENT
    @DeleteMapping("/students/{name}")
    public String deleteStudent(@PathVariable String name) {
    	studentService.deleteById(name);
        return "Deleted successfully";
    }

   
}

