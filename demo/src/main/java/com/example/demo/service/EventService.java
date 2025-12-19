package com.example.demo.service;



import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Event;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.EventRepository;

import lombok.Data;

import java.util.Optional;
@Service
@Data
public class EventService {
    private final EventRepository eventRepository;
    
    public EventService(EventRepository eventRepository)
    {
        this.eventRepository=eventRepository;
    }
    public Event createEvent(Event event)
    {
        return eventRepository.save(event);
    }
    public Event getEventById(Long id)
    {
        Optional<Event>event=eventRepository.findById(id);
        return event.orElseThrow(() -> new RuntimeException("Event not found"));
    }
    public Event updateEvent(Long id,Event updatedEvent)
    {
        Event existingEvent=getEventById(id);
        existingEvent.setEventName(updatedEvent.getEventName());
        existingEvent.setLocation(updatedEvent.getLocation());
        existingEvent.setDate(updatedEvent.getDate());
        existingEvent.setTime(updatedEvent.getTime());
        existingEvent.setAvailableSeats(updatedEvent.getAvailableSeats());
        return eventRepository.save(existingEvent);
    }
    public void deleteEvent(Long id)
    {
        if(!eventRepository.existsById(id))
        {
            throw new ResourceNotFoundException("Event not found with ID: "+id);
        }
        eventRepository.deleteById(id);
    }
    public Page<Event> getAllEvents(Pageable pageable) {
        
        return eventRepository.findAll(pageable);
    }

}