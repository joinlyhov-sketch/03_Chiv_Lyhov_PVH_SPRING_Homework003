package org.example.spring_homework003.model.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VenuesRequest {
    @NotBlank
    @NotNull
    @Size(min = 3,max=50,message = "Venue name must be between 3 and 10 charachers")
    private String venueName;

    @NotBlank
    @NotNull
    private String location;
}
