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
public class Bootcamp {

    @NotEmpty(message = "id cannot be empty")
    @Size(min = 2, max = 10, message = "id must be between 2 and 10 characters")
    private String id;

    @NotEmpty(message = "name cannot be empty")
    @Size(min = 3, max = 30, message = "name must be between 3 and 30 characters")
    private String name;

    @NotNull(message = "capacity cannot be null")
    @Min(value = 1, message = "capacity must be at least 1")
    private Integer capacity;

    @NotNull(message = "enrolled count cannot be null")
    @PositiveOrZero(message = "enrolled count cannot be negative")
    private Integer enrolledCount = 0;

    @NotNull(message = "start date cannot be null")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;
}
