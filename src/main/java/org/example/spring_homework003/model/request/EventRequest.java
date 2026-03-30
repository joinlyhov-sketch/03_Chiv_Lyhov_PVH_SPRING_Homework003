package org.example.spring_homework003.model.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventRequest {

    @NotBlank
    @NotNull
    private String eventName;
    @NotNull
    private String eventDate;
    @NotNull
    private Long venueId;
    @NotNull
    private List<Long> attendeeIds;
}
