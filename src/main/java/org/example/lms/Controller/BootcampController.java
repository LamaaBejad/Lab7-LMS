package org.example.lms.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.lms.ApiResponse.ApiResponse;
import org.example.lms.Model.Bootcamp;
import org.example.lms.Service.BootcampService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/bootcamp")
@RequiredArgsConstructor
public class BootcampController {

    private final BootcampService bootcampService;

    @GetMapping("/get")
    public ResponseEntity<?> getBootcamps() {
        return ResponseEntity.status(200).body(bootcampService.getBootcamps());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addBootcamp(@RequestBody @Valid Bootcamp bootcamp, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        bootcampService.addBootcamp(bootcamp);
        return ResponseEntity.status(200).body(new ApiResponse("bootcamp added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateBootcamp(@PathVariable String id, @RequestBody @Valid Bootcamp bootcamp, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        boolean isUpdated = bootcampService.updateBootcamp(id, bootcamp);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("bootcamp updated"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("bootcamp not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteBootcamp(@PathVariable String id) {
        boolean isDeleted = bootcampService.deleteBootcamp(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("bootcamp deleted"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("bootcamp not found"));
    }

    // Logic 1: get one bootcamp by id
    @GetMapping("/get/{id}")
    public ResponseEntity<?> getBootcampById(@PathVariable String id) {
        Bootcamp bootcamp = bootcampService.getBootcampById(id);
        if (bootcamp == null) {
            return ResponseEntity.status(404).body(new ApiResponse("bootcamp not found"));
        }
        return ResponseEntity.status(200).body(bootcamp);
    }

    // Logic 2: bootcamps that still have free seats
    @GetMapping("/available")
    public ResponseEntity<?> getAvailableBootcamps() {
        ArrayList<Bootcamp> result = bootcampService.getAvailableBootcamps();
        if (result.isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("no available bootcamps"));
        }
        return ResponseEntity.status(200).body(result);
    }

    // Logic 3: bootcamps that start after today
    @GetMapping("/upcoming")
    public ResponseEntity<?> getUpcomingBootcamps() {
        ArrayList<Bootcamp> result = bootcampService.getUpcomingBootcamps();
        if (result.isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("no upcoming bootcamps"));
        }
        return ResponseEntity.status(200).body(result);
    }

    // Logic 4: change the capacity of a bootcamp
    @PutMapping("/capacity/{id}/{capacity}")
    public ResponseEntity<?> changeCapacity(@PathVariable String id, @PathVariable Integer capacity) {
        int result = bootcampService.changeCapacity(id, capacity);
        if (result == 0) {
            return ResponseEntity.status(404).body(new ApiResponse("bootcamp not found"));
        }
        if (result == 1) {
            return ResponseEntity.status(400).body(new ApiResponse("capacity cannot be less than enrolled students"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("capacity changed"));
    }
}
