package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface EventRepository extends JpaRepository<EventEntity, Long> {

    @Query("SELECT e.registration FROM EventEntity e WHERE e.eventId = ?1")
    Optional<Registration> findRegistration(String eventId);
}
