package org.example.lms.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.lms.ApiResponse.ApiResponse;
import org.example.lms.Model.Course;
import org.example.lms.Service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping("/get")
    public ResponseEntity<?> getCourses() {
        return ResponseEntity.status(200).body(courseService.getCourses());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@RequestBody @Valid Course course, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        courseService.addCourse(course);
        return ResponseEntity.status(200).body(new ApiResponse("course added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable String id, @RequestBody @Valid Course course, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        boolean isUpdated = courseService.updateCourse(id, course);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("course updated"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("course not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable String id) {
        boolean isDeleted = courseService.deleteCourse(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("course deleted"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("course not found"));
    }

    // Logic 1: all courses of one bootcamp
    @GetMapping("/bootcamp/{bootcampId}")
    public ResponseEntity<?> getCoursesByBootcamp(@PathVariable String bootcampId) {
        ArrayList<Course> result = courseService.getCoursesByBootcamp(bootcampId);
        if (result.isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("no courses for this bootcamp"));
        }
        return ResponseEntity.status(200).body(result);
    }

    // Logic 2: courses with one level
    @GetMapping("/level/{level}")
    public ResponseEntity<?> getCoursesByLevel(@PathVariable String level) {
        ArrayList<Course> result = courseService.getCoursesByLevel(level);
        if (result.isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("no courses with this level"));
        }
        return ResponseEntity.status(200).body(result);
    }

    // Logic 3: courses with hours X or above
    @GetMapping("/hours/{hours}")
    public ResponseEntity<?> getCoursesByMinHours(@PathVariable Integer hours) {
        ArrayList<Course> result = courseService.getCoursesByMinHours(hours);
        if (result.isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("no courses with these hours or above"));
        }
        return ResponseEntity.status(200).body(result);
    }

    // Logic 4: total hours of all courses in one bootcamp
    @GetMapping("/total-hours/{bootcampId}")
    public ResponseEntity<?> getTotalHours(@PathVariable String bootcampId) {
        int total = courseService.getTotalHours(bootcampId);
        if (total == 0) {
            return ResponseEntity.status(404).body(new ApiResponse("no courses in this bootcamp"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("total hours: " + total));
    }
}
