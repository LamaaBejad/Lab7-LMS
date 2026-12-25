package org.example.lms.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student {

    @NotEmpty(message = "id cannot be empty")
    @Size(min = 2, max = 10, message = "id must be between 2 and 10 characters")
    private String id;

    @NotEmpty(message = "name cannot be empty")
    @Size(min = 3, max = 20, message = "name must be between 3 and 20 characters")
    @Pattern(regexp = "^[a-zA-Z ]+$", message = "name must contain letters only")
    private String name;

    @NotEmpty(message = "email cannot be empty")
    @Email(message = "email must be valid")
    private String email;

    @NotNull(message = "age cannot be null")
    @Min(value = 18, message = "age must be at least 18")
    private Integer age;

    @NotNull(message = "gpa cannot be null")
    @DecimalMin(value = "0.0", message = "gpa must be at least 0")
    @DecimalMax(value = "5.0", message = "gpa must be at most 5")
    private Double gpa;

    // filled by the enroll endpoint
    private String bootcampId;

    @NotNull(message = "completed cannot be null")
    private Boolean completed;
}
