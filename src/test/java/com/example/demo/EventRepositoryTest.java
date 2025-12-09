package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class EventRepositoryTest {

    @Autowired
    private EventRepository eventRepository;

    @Test
    void shouldFindRegistration() {
        String eventId = "test-event-id-123";
        Registration registration = new Registration(
                "john.doe",
                5,
                LocalDateTime.of(2024, 1, 15, 10, 0),
                LocalDate.of(2024, 1, 20)
        );

        EventEntity eventEntity = new EventEntity(
                eventId,
                "Test Event",
                1L,
                100,
                BigDecimal.valueOf(50.00),
                registration
        );

        eventRepository.save(eventEntity);

        Optional<Registration> registration1 = eventRepository.findRegistration(eventId);

    }

}
