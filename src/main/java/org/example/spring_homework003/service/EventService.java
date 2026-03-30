package org.example.spring_homework003.service;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.example.spring_homework003.model.entity.Event;
import org.example.spring_homework003.model.request.EventRequest;

import java.util.List;

public interface EventService {
    List<Event> getAllEvents(@Positive Integer page, @Positive Integer size);

    Event getEventById(@Positive Long id);

    Event saveEvent(@Valid EventRequest request);
    Event updateEvent(Long eventId, EventRequest request);
    boolean deleteEvent(@Positive Long eventId);
}
