package inspringboot.lab7.Model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Classroom {

    @NotEmpty(message = "id cannot be empty")
    private String id;

    private Boolean smart ;

    @NotNull(message = "numberOfChairs cannot be null")
    @Min(value = 1, message = "numberOfChairs must be at least 1")
    private Integer numberOfChairs;

    @NotNull(message = "reserved cannot be null")
    private Boolean reserved;

}
