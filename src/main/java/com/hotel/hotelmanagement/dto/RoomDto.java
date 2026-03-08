package com.hotel.hotelmanagement.dto;

import java.math.BigDecimal;
import java.util.UUID;
import com.hotel.hotelmanagement.domain.RoomType;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoomDto {

  private java.util.UUID id;
  private Integer capacity;
  private Boolean isAvailable;
  private BigDecimal pricePerNight;
  private String roomNumber;
  private RoomType type;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
