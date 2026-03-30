package org.example.spring_homework003.model.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AttendeeRequest {
    @NotBlank
    @NotNull
    @Size(min = 3,max=50,message = "attendeeName must be between 3 and 50 charachers")
    private String attendeeName;
    @NotBlank
    @NotNull
    @Email
    private String email;
}
