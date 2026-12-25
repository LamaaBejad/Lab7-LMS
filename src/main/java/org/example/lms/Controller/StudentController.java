package org.example.lms.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.lms.ApiResponse.ApiResponse;
import org.example.lms.Model.Student;
import org.example.lms.Service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/get")
    public ResponseEntity<?> getStudents() {
        return ResponseEntity.status(200).body(studentService.getStudents());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody @Valid Student student, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        studentService.addStudent(student);
        return ResponseEntity.status(200).body(new ApiResponse("student added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable String id, @RequestBody @Valid Student student, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        boolean isUpdated = studentService.updateStudent(id, student);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("student updated"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("student not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable String id) {
        boolean isDeleted = studentService.deleteStudent(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("student deleted"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("student not found"));
    }

    // Logic 1: enroll a student in a bootcamp
    @PutMapping("/enroll/{studentId}/{bootcampId}")
    public ResponseEntity<?> enrollStudent(@PathVariable String studentId, @PathVariable String bootcampId) {
        int result = studentService.enrollStudent(studentId, bootcampId);
        if (result == 0) {
            return ResponseEntity.status(404).body(new ApiResponse("student not found"));
        }
        if (result == 1) {
            return ResponseEntity.status(404).body(new ApiResponse("bootcamp not found"));
        }
        if (result == 2) {
            return ResponseEntity.status(400).body(new ApiResponse("student is already enrolled in a bootcamp"));
        }
        if (result == 3) {
            return ResponseEntity.status(400).body(new ApiResponse("bootcamp is full"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("student enrolled in the bootcamp"));
    }

    // Logic 2: honour students (gpa 4.5 or above)
    @GetMapping("/honour")
    public ResponseEntity<?> getHonourStudents() {
        ArrayList<Student> result = studentService.getHonourStudents();
        if (result.isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("no honour students"));
        }
        return ResponseEntity.status(200).body(result);
    }

    // Logic 3: students enrolled in one bootcamp
    @GetMapping("/bootcamp/{bootcampId}")
    public ResponseEntity<?> getStudentsByBootcamp(@PathVariable String bootcampId) {
        ArrayList<Student> result = studentService.getStudentsByBootcamp(bootcampId);
        if (result.isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("no students in this bootcamp"));
        }
        return ResponseEntity.status(200).body(result);
    }

    // Logic 4: mark a student as completed
    @PutMapping("/complete/{id}")
    public ResponseEntity<?> completeStudent(@PathVariable String id) {
        int result = studentService.completeStudent(id);
        if (result == 0) {
            return ResponseEntity.status(404).body(new ApiResponse("student not found"));
        }
        if (result == 1) {
            return ResponseEntity.status(400).body(new ApiResponse("student is not enrolled in a bootcamp"));
        }
        if (result == 2) {
            return ResponseEntity.status(400).body(new ApiResponse("student already completed"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("student marked as completed"));
    }
}
