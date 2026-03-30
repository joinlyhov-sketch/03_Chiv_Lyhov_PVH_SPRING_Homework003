package org.example.spring_homework003.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.apache.ibatis.annotations.Delete;
import org.example.spring_homework003.exception.NotFoundException;
import org.example.spring_homework003.model.entity.Venues;
import org.example.spring_homework003.model.request.VenuesRequest;
import org.example.spring_homework003.model.response.ApiResponse;
import org.example.spring_homework003.service.VenueService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("api/v1/venues")
@RequiredArgsConstructor
public class VenueController {
    private final VenueService venueService;


    @GetMapping
    public ResponseEntity<ApiResponse<List<Venues>>> getAllVenues(@Positive @RequestParam(defaultValue = "1") Integer page,@Positive @RequestParam(defaultValue = "10") Integer size){
        List<Venues> venues = venueService.getAllVenues(page,size);
        ApiResponse<List<Venues>> response = ApiResponse.<List<Venues>>builder().isSuccess(true).status(HttpStatus.OK.value()).message("Retrieved venues successfully").payload(venues).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{venue-id}")
    public ResponseEntity<ApiResponse<Venues>> getVenueById(@Positive @PathVariable("venue-id") Long id){
        Venues venues = venueService.getVenueById(id);
        ApiResponse<Venues> response = ApiResponse.<Venues>builder().isSuccess(true).status(HttpStatus.OK.value()).message("Retrieved venue with id "+venues.getVenueId()+" successfully").payload(venues).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Venues>> saveVenue(@RequestBody @Valid VenuesRequest request){
        Venues venues = venueService.saveVenue(request);
        ApiResponse<Venues> response = ApiResponse.<Venues>builder().isSuccess(true).status(HttpStatus.CREATED.value()).message("Created venue successfully").payload(venues).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @PutMapping("/{venue-id}")
    public ResponseEntity<ApiResponse<Venues>> updateVenue(@Positive @PathVariable("venue-id") Long id,@Valid @RequestBody VenuesRequest request){
        Venues venue = venueService.updateVenue(id,request);
        ApiResponse<Venues> response = ApiResponse.<Venues>builder().isSuccess(true).status(HttpStatus.OK.value()).message("Updated venue with id "+venue.getVenueId()+" successfully").payload(venue).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{venue-id}")
    public ResponseEntity<ApiResponse<Venues>> deleteVenues(@Positive @PathVariable("venue-id") Long id){
        venueService.deleteVenue(id);
        ApiResponse<Venues> response = ApiResponse.<Venues>builder().isSuccess(true).status(HttpStatus.OK.value()).message("Deleted venue with id "+id+" successfully").payload(null).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
