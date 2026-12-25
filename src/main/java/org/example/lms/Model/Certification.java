package org.example.lms.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Certification {

    @NotEmpty(message = "id cannot be empty")
    private String id;

    @NotEmpty(message = "student id cannot be empty")
    private String studentId;

    @NotEmpty(message = "bootcamp id cannot be empty")
    private String bootcampId;

    @NotNull(message = "issue date cannot be null")
    @PastOrPresent(message = "issue date cannot be in the future")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate issueDate;
}
