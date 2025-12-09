package com.example.demo;

import io.hypersistence.utils.hibernate.type.json.JsonBinaryType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Type;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString(callSuper = true)
@Entity
public class EventEntity {

    @Column(length = 36)
    @Id
    private String eventId;

    private String name;

    private Long ownerId;

    private Integer maxPlaces;

    private BigDecimal cost;

    @Type(JsonBinaryType.class)
    @Column(columnDefinition = "jsonb")
    private Registration registration = new Registration("name", 3, LocalDateTime.now(), LocalDate.now().plusDays(4));
}
