package org.example.spring_homework003.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.spring_homework003.exception.NotFoundException;
import org.example.spring_homework003.model.entity.Event;
import org.example.spring_homework003.model.request.EventRequest;
import org.example.spring_homework003.repository.EventAttendeeRepository;
import org.example.spring_homework003.repository.EventRepository;
import org.example.spring_homework003.service.EventService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {
    private final EventRepository eventRepository;
    private final EventAttendeeRepository eventAttendeeRepository;

    @Override
    public List<Event> getAllEvents(Integer page, Integer size) {
        int offset = (page - 1) * size;
        return eventRepository.getAllEvents(offset,size);
    }

    @Override
    public Event getEventById(Long id) {
        Event event = eventRepository.getEventById(id);
        if (event == null){
            throw new NotFoundException("Event Id "+id+" Not Found");
        }
        return event;
    }

    @Override
    public Event saveEvent(EventRequest request) {
        Event event = eventRepository.saveEvent(request);
        for (Long attendeeId : request.getAttendeeIds()) {
            eventAttendeeRepository.insertEventAndAttendee(
                    event.getEventId(),
                    attendeeId
            );
        }
        return eventRepository.getEventById(event.getEventId());
    }

    @Override
    public Event updateEvent(Long eventId, EventRequest request) {
        Event updated = eventRepository.updateEvent(eventId, request);
        if (updated != null) {
            eventAttendeeRepository.deleteByEventId(eventId);
            if (request.getAttendeeIds() != null) {
                for (Long attendeeId : request.getAttendeeIds()) {
                    eventAttendeeRepository.insertEventAndAttendee(eventId, attendeeId);
                }
            }
        }
        return eventRepository.getEventById(eventId);
    }

    @Override
    public boolean deleteEvent(Long eventId) {

        Event event = eventRepository.getEventById(eventId);
        if (event == null) {
            return false;
        }

        eventAttendeeRepository.deleteByEventId(eventId);

        eventRepository.deleteEvent(eventId);

        return true;
    }
}
