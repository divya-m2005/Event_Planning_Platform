package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Venue;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.VenueRepository;

import lombok.Data;



@Service
@Data
public class VenueService {

    private final VenueRepository venueRepository;
    
    public VenueService(VenueRepository venueRepository)
    {
        this.venueRepository=venueRepository;
    }
    public Venue createVenue(Venue venue)
    {
        return venueRepository.save(venue);
    }
    public Venue getVenueById(Long id) {
        Optional<Venue>venue=venueRepository.findById(id);
        return venue.orElseThrow(()->
        new RuntimeException("Venue not found"));
        
    }
    public List<Venue> getAllVenues() {
        return venueRepository.findAll();
    }
    public Venue updateVenue(long id, Venue updatedVenue) {
        Venue existingVenue=getVenueById(id);
            existingVenue.setName(updatedVenue.getName());
            existingVenue.setLocation(updatedVenue.getLocation());
            existingVenue.setCapacity(updatedVenue.getCapacity());
            return venueRepository.save(existingVenue);
        
    }
    public void deleteVenue(long id) {
       
        if(!venueRepository.existsById(id))
        {
            throw new ResourceNotFoundException("Venue not found with ID: "+id);
        }
        venueRepository.deleteById(id);
    }
    

}
