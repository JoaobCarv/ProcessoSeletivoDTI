package com.ProcessoSeletivoDTI.apinotas.controller;

import com.ProcessoSeletivoDTI.apinotas.model.Student;
import com.ProcessoSeletivoDTI.apinotas.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:5173")

@RestController
@RequestMapping("/dashboard")
public class StudentController {

    private final StudentService studentService;
     public StudentController(StudentService studentService){
         this.studentService = studentService;
     }

    @GetMapping()
    public Map<String, Object> dashboard() {
        return studentService.dashboard();
    }

    @GetMapping("/students")
    public List<Student> returnALL() {
         return studentService.returnALL();
    }

    @GetMapping("/{id}")
    public Student findById(@PathVariable Long id){
         return studentService.returnById(id).orElse(null);
    }

    @PostMapping
    public Student saveStudent (@RequestBody Student student){
         return studentService.saveStudent(student);
    }

    @DeleteMapping("/{id}")
    public void delete (@PathVariable Long id) {
         studentService.delete(id);
    }


}


