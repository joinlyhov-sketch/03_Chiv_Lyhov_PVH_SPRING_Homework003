package org.example.spring_homework003.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.spring_homework003.exception.DuplicateException;
import org.example.spring_homework003.exception.NotFoundException;
import org.example.spring_homework003.model.entity.Venues;
import org.example.spring_homework003.model.request.VenuesRequest;
import org.example.spring_homework003.repository.VenueRepository;
import org.example.spring_homework003.service.VenueService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VenueServiceImpl implements VenueService {

    private final VenueRepository venueRepository;

    @Override
    public List<Venues> getAllVenues(Integer page, Integer size) {
        int offset = (page - 1) * size;
        return venueRepository.getAllVenues(offset,size);
    }

    @Override
    public Venues saveVenue(VenuesRequest request) {
        if (venueRepository.existsByName(request.getVenueName())) {
            throw new DuplicateException("Venue name already exists");
        }
        return venueRepository.saveVenue(request);
    }

    @Override
    public Venues getVenueById(Long id) {
        Venues venues = venueRepository.getVenueById(id);
        if (venues == null){
            throw new NotFoundException("Venue with id "+id+" not found");
        }
        return venues;
    }

    @Override
    public Venues updateVenue(Long id, VenuesRequest request) {

        if (venueRepository.existsByName(request.getVenueName())) {
            throw new DuplicateException("Venue name already exists");
        }

        Venues venue = venueRepository.updateVenue(id,request);
        if (venue == null){
            throw new NotFoundException("Venue with id "+id+" not found");
        }
        return venue;
    }

    @Override
    public Venues deleteVenue(Long id) {
        Venues venue = venueRepository.deleteVenue(id);
        if (venue == null){
            throw new NotFoundException("Venues Id "+id+" Not Found");
        }
        return venue;
    }
}
