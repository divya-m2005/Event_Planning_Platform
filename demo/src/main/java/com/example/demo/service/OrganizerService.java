package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Organizer;
// import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.OrganizerRepository;

@Service
public class OrganizerService {
    private final OrganizerRepository organizerRespository;

    public OrganizerService(OrganizerRepository organizerRepository) {
        this.organizerRespository = organizerRepository;
    }

    public Organizer createOrganizer(Organizer organizer) {
        return organizerRespository.save(organizer);
    }

    public List<Organizer> getAllOrganizers() {
        return organizerRespository.findAll();
    }

    public Organizer getOrganizerById(Long id) {
        Optional<Organizer> organizer = organizerRespository.findById(id);
        return organizer.orElseThrow(() -> new RuntimeException("Organizer not found"));
    }

    public void deleteOrganizer(Long id) {
        organizerRespository.deleteById(id);
    }

    public Page<Organizer> getPaginatedOrganizers(Pageable pageable) {
        return organizerRespository.findAll(pageable);
    }

   
    }
