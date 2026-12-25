package org.example.lms.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.lms.ApiResponse.ApiResponse;
import org.example.lms.Model.Certification;
import org.example.lms.Service.CertificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/certification")
@RequiredArgsConstructor
public class CertificationController {

    private final CertificationService certificationService;

    @GetMapping("/get")
    public ResponseEntity<?> getCertifications() {
        return ResponseEntity.status(200).body(certificationService.getCertifications());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCertification(@RequestBody @Valid Certification certification, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        certificationService.addCertification(certification);
        return ResponseEntity.status(200).body(new ApiResponse("certification added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCertification(@PathVariable String id, @RequestBody @Valid Certification certification, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        boolean isUpdated = certificationService.updateCertification(id, certification);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("certification updated"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("certification not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCertification(@PathVariable String id) {
        boolean isDeleted = certificationService.deleteCertification(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("certification deleted"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("certification not found"));
    }

    // Logic 1: issue a certificate to a student who completed the bootcamp
    @PostMapping("/issue/{studentId}")
    public ResponseEntity<?> issueCertification(@PathVariable String studentId) {
        int result = certificationService.issueCertification(studentId);
        if (result == 0) {
            return ResponseEntity.status(404).body(new ApiResponse("student not found"));
        }
        if (result == 1) {
            return ResponseEntity.status(400).body(new ApiResponse("student is not enrolled in a bootcamp"));
        }
        if (result == 2) {
            return ResponseEntity.status(400).body(new ApiResponse("student has not completed the bootcamp"));
        }
        if (result == 3) {
            return ResponseEntity.status(400).body(new ApiResponse("student already has a certificate"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("certificate issued"));
    }

    // Logic 2: the certificate of one student
    @GetMapping("/student/{studentId}")
    public ResponseEntity<?> getCertificationByStudent(@PathVariable String studentId) {
        Certification certification = certificationService.getCertificationByStudent(studentId);
        if (certification == null) {
            return ResponseEntity.status(404).body(new ApiResponse("no certificate for this student"));
        }
        return ResponseEntity.status(200).body(certification);
    }

    // Logic 3: all certificates of one bootcamp
    @GetMapping("/bootcamp/{bootcampId}")
    public ResponseEntity<?> getCertificationsByBootcamp(@PathVariable String bootcampId) {
        ArrayList<Certification> result = certificationService.getCertificationsByBootcamp(bootcampId);
        if (result.isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("no certificates for this bootcamp"));
        }
        return ResponseEntity.status(200).body(result);
    }

    // Logic 4: certificates issued on or after a date (yyyy-MM-dd)
    @GetMapping("/after/{date}")
    public ResponseEntity<?> getCertificationsAfter(@PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date) {
        ArrayList<Certification> result = certificationService.getCertificationsAfter(date);
        if (result.isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("no certificates after this date"));
        }
        return ResponseEntity.status(200).body(result);
    }
}
