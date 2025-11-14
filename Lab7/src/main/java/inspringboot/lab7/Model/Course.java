package inspringboot.lab7.Model;


import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Course {

    @NotEmpty(message = "id cannot be empty")
    private String id;

    @NotEmpty(message = "name cannot be empty")
    @Size(min = 3, max = 50, message = "name must be between 3 and 50 characters")
    private String name;

    @NotEmpty(message = "teacherName cannot be empty")
    @Size(min = 3, max = 50, message = "teacherName must be between 3 and 50 characters")
    private String teacherName;

    @NotNull(message = "capacity cannot be null")
    @Min(value = 1, message = "capacity must be at least 1")
    @Max(value = 300, message = "capacity cannot be more than 300")
    private Integer capacity;

    @NotNull(message = "started cannot be null")
    private Boolean started;

}
