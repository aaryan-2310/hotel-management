package com.hotel.hotelmanagement.controller;

import com.hotel.hotelmanagement.dto.HotelDto;
import com.hotel.hotelmanagement.service.HotelService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import java.net.URI;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.UUID;

@RestController
@RequestMapping("/api/hotels")
@RequiredArgsConstructor
@Tag(name = "Hotel", description = "Hotel CRUD operations")
public class HotelController {

  private final HotelService service;

  // <SPEC_FORGE:CONTROLLER:Hotel:GENERATED:V1:START>
  @GetMapping
  @PreAuthorize("isAuthenticated()")
  @Operation(summary = "List all Hotel records")
  public Page<HotelDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @PreAuthorize("isAuthenticated()")
  @Operation(summary = "Find Hotel by ID")
  public ResponseEntity<HotelDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @PreAuthorize("hasRole('ADMIN')")
  @Operation(summary = "Create a new Hotel")
  public ResponseEntity<HotelDto> create(@RequestBody HotelDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/hotels/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @PreAuthorize("hasRole('ADMIN')")
  @Operation(summary = "Update Hotel by ID")
  public ResponseEntity<HotelDto> update(
      @PathVariable UUID id, @RequestBody HotelDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasRole('ADMIN')")
  @Operation(summary = "Delete Hotel by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
  // <SPEC_FORGE:CONTROLLER:Hotel:GENERATED:V1:END>
}
