package org.example.lms.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Course {

    @NotEmpty(message = "id cannot be empty")
    @Size(min = 2, max = 10, message = "id must be between 2 and 10 characters")
    private String id;

    @NotEmpty(message = "title cannot be empty")
    @Size(min = 3, max = 30, message = "title must be between 3 and 30 characters")
    private String title;

    @NotEmpty(message = "bootcamp id cannot be empty")
    private String bootcampId;

    @NotNull(message = "hours cannot be null")
    @Positive(message = "hours must be positive")
    private Integer hours;

    @NotEmpty(message = "level cannot be empty")
    @Pattern(regexp = "^(beginner|intermediate|advanced)$", message = "level must be beginner, intermediate or advanced")
    private String level;
}
