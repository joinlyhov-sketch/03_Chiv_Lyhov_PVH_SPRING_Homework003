package org.example.spring_homework003.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.example.spring_homework003.model.entity.Attendee;
import org.example.spring_homework003.model.entity.Attendee;
import org.example.spring_homework003.model.request.AttendeeRequest;
import org.example.spring_homework003.model.response.ApiResponse;
import org.example.spring_homework003.service.AttendeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("api/v1/attendee")
@RequiredArgsConstructor
public class AttendeeController {

    private final AttendeeService attendeeService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Attendee>>> getAllAttendees(@Positive @RequestParam(defaultValue = "1") Integer page,@Positive @RequestParam(defaultValue = "10") Integer size){
        List<Attendee> attendee = attendeeService.getAllAttendee(page,size);
        ApiResponse<List<Attendee>> response = ApiResponse.<List<Attendee>>builder().isSuccess(true).status(HttpStatus.OK.value()).message("Retrieved attendee successfully").payload(attendee).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);

    }
    @GetMapping("/{attendee-id}")
    public ResponseEntity<ApiResponse<Attendee>> getAttendeeById(@Positive @PathVariable("attendee-id") Long id){
        Attendee attendees = attendeeService.getAttendeeById(id);
        ApiResponse<Attendee> response = ApiResponse.<Attendee>builder().isSuccess(true).status(HttpStatus.OK.value()).message("Retrieved attendee with id "+attendees.getAttendeeId()+" successfully").payload(attendees).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Attendee>> saveAttendee(@RequestBody @Valid AttendeeRequest request){
        Attendee attendees = attendeeService.saveAttendee(request);
        ApiResponse<Attendee> response = ApiResponse.<Attendee>builder().isSuccess(true).status(HttpStatus.CREATED.value()).message("Created attendee successfully").payload(attendees).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @PutMapping("/{attendee-id}")
    public ResponseEntity<ApiResponse<Attendee>> updateAttendee(@Positive @PathVariable("attendee-id") Long id,@Valid @RequestBody AttendeeRequest request){
        Attendee attendee = attendeeService.updateAttendee(id,request);
        ApiResponse<Attendee> response = ApiResponse.<Attendee>builder().isSuccess(true).status(HttpStatus.OK.value()).message("Updated attendee with id "+attendee.getAttendeeId()+" successfully").payload(attendee).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{attendee-id}")
    public ResponseEntity<ApiResponse<Attendee>> deleteAttendee(@Positive @PathVariable("attendee-id") Long id){
        attendeeService.deleteAttendee(id);
        ApiResponse<Attendee> response = ApiResponse.<Attendee>builder().isSuccess(true).status(HttpStatus.OK.value()).message("Deleted attendee with id "+id+" successfully").payload(null).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
