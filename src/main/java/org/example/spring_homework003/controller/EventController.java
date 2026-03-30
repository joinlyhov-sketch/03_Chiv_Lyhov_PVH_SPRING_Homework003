package org.example.spring_homework003.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.example.spring_homework003.exception.NotFoundException;
import org.example.spring_homework003.model.entity.Event;
import org.example.spring_homework003.model.request.EventRequest;
import org.example.spring_homework003.model.response.ApiResponse;
import org.example.spring_homework003.service.EventService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;


@RestController
@RequestMapping("api/v1/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Event>>> getAllEvents(
            @Positive @RequestParam(defaultValue = "1") Integer page,
            @Positive @RequestParam(defaultValue = "10") Integer size) {

        List<Event> events = eventService.getAllEvents(page, size);

        ApiResponse<List<Event>> response = ApiResponse.<List<Event>>builder()
                .isSuccess(true)
                .status(HttpStatus.OK.value())
                .message("Retrieved events successfully")
                .payload(events)
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{event-id}")
    public ResponseEntity<ApiResponse<Event>> getEventById(
            @Positive @PathVariable("event-id") Long id) {

        Event event = eventService.getEventById(id);

        ApiResponse<Event> response = ApiResponse.<Event>builder()
                .isSuccess(true)
                .status(HttpStatus.OK.value())
                .message("Retrieved event id " + id + " successfully")
                .payload(event)
                .build();

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Event>> saveEvent(
            @RequestBody @Valid EventRequest request) {

        Event event = eventService.saveEvent(request);

        ApiResponse<Event> response = ApiResponse.<Event>builder()
                .isSuccess(true)
                .status(HttpStatus.CREATED.value())
                .message("Created event successfully")
                .payload(event)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{event-id}")
    public ResponseEntity<ApiResponse<Event>> updateEvent(
            @PathVariable("event-id") Long id,
            @RequestBody @Valid EventRequest request) {

        Event event = eventService.updateEvent(id, request);

        ApiResponse<Event> response = ApiResponse.<Event>builder()
                .isSuccess(true)
                .status(HttpStatus.OK.value())
                .message("Updated event successfully")
                .payload(event)
                .build();

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{event-id}")
    public ResponseEntity<ApiResponse<Boolean>> deleteEvent(
            @PathVariable("event-id") Long id) {

        boolean deleted = eventService.deleteEvent(id);

        if(!deleted){
            throw new NotFoundException("Event Id not Found");
        }
        ApiResponse<Boolean> response = ApiResponse.<Boolean>builder()
                .isSuccess(deleted)
                .status(HttpStatus.OK.value())
                .message("Deleted event successfully")
                .payload(deleted)
                .build();

        return ResponseEntity.status(
               HttpStatus.OK
        ).body(response);
    }
}