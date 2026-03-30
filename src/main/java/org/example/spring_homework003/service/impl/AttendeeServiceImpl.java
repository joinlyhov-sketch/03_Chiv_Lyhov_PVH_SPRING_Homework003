package org.example.spring_homework003.service.impl;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.example.spring_homework003.exception.DuplicateException;
import org.example.spring_homework003.exception.NotFoundException;
import org.example.spring_homework003.model.entity.Attendee;
import org.example.spring_homework003.model.entity.Attendee;

import org.example.spring_homework003.model.request.AttendeeRequest;
import org.example.spring_homework003.model.response.ApiResponse;
import org.example.spring_homework003.repository.AttendeeRepository;
import org.example.spring_homework003.service.AttendeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendeeServiceImpl implements AttendeeService {
    private final AttendeeRepository attendeeRepository;

    @Override
    public List<Attendee> getAllAttendee(Integer page, Integer size) {
        int offset = (page - 1)* size;
        return attendeeRepository.getAllAttendee(offset,size);
    }

    @Override
    public Attendee saveAttendee(AttendeeRequest request) {
        if (attendeeRepository.existsByName(request.getAttendeeName())) {
            throw new DuplicateException("Venue name already exists");
        }
        return attendeeRepository.saveAttendee(request);
    }

    @Override
    public Attendee getAttendeeById(Long id) {
        Attendee attendees = attendeeRepository.getAttendeeById(id);
        if (attendees == null){
            throw new NotFoundException("Venue with id "+id+" not found");
        }
        return attendees;
    }

    @Override
    public Attendee updateAttendee(Long id, AttendeeRequest request) {

        if (attendeeRepository.existsByName(request.getAttendeeName())) {
            throw new DuplicateException("Venue name already exists");
        }

        Attendee attendee = attendeeRepository.updateAttendee(id,request);
        if (attendee == null){
            throw new NotFoundException("Venue with id "+id+" not found");
        }
        return attendee;
    }

    @Override
    public Attendee deleteAttendee(Long id) {
        Attendee attendee = attendeeRepository.deleteAttendee(id);
        if (attendee == null){
            throw new NotFoundException("Attendee Id "+id+" Not Found");
        }
        return attendee;
    }

}
