package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Organizer;

@Repository
public interface OrganizerRepository extends JpaRepository<Organizer, Long> {

    

}
