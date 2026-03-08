package com.hotel.hotelmanagement.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HotelDto {

  private java.util.UUID id;
  private String address;
  private String city;
  private String email;
  private String name;
  private String phoneNumber;
  private BigDecimal rating;
  private String state;
  private String zipCode;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
