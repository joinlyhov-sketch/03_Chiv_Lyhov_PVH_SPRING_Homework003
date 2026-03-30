package org.example.spring_homework003.service;


import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.example.spring_homework003.model.entity.Attendee;
import org.example.spring_homework003.model.entity.Venues;
import org.example.spring_homework003.model.request.AttendeeRequest;
import org.example.spring_homework003.model.request.VenuesRequest;

import java.util.List;

public interface AttendeeService {
    List<Attendee> getAllAttendee(@Positive Integer page, @Positive Integer size);

    Attendee getAttendeeById(@Positive Long id);

    Attendee saveAttendee(AttendeeRequest request);

    Attendee updateAttendee(@Positive Long id, @Valid AttendeeRequest request);

    Attendee deleteAttendee(Long id);
}
