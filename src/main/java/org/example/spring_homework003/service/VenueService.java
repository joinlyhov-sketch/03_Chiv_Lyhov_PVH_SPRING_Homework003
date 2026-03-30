package org.example.spring_homework003.service;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.example.spring_homework003.model.entity.Venues;
import org.example.spring_homework003.model.request.VenuesRequest;

import java.util.List;

public interface VenueService {

    List<Venues> getAllVenues(Integer page, Integer size);

    Venues saveVenue(VenuesRequest request);

    Venues getVenueById(Long id);

    Venues updateVenue(@Positive Long id, @Valid VenuesRequest request);

    Venues deleteVenue(Long id);
}
