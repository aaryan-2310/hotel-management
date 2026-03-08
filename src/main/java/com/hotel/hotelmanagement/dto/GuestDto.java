package com.hotel.hotelmanagement.dto;

import java.util.UUID;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GuestDto {

  private java.util.UUID id;
  private String address;
  private String city;
  private String email;
  private String firstName;
  private String lastName;
  private String phoneNumber;
  private String state;
  private String zipCode;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
