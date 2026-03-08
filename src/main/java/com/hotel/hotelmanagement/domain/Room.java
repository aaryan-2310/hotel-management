package com.hotel.hotelmanagement.domain;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "rooms")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Room implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false)
  private java.util.UUID id;

  // <SPEC_FORGE:ENTITY:Room:GENERATED:V1:START>
  @Column(name = "capacity", nullable = false)
  private Integer capacity;

  @Column(name = "is_available", nullable = false)
  private Boolean isAvailable;

  @Column(name = "price_per_night", nullable = false)
  private BigDecimal pricePerNight;

  @Column(name = "room_number", nullable = false)
  private String roomNumber;

  @Column(name = "type", nullable = false)
  private RoomType type;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "hotel_id")
  private Hotel hotel;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;
  // <SPEC_FORGE:ENTITY:Room:GENERATED:V1:END>
}
