package com.hotel.hotelmanagement.controller;

import com.hotel.hotelmanagement.dto.GuestDto;
import com.hotel.hotelmanagement.service.GuestService;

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
@RequestMapping("/api/guests")
@RequiredArgsConstructor
@Tag(name = "Guest", description = "Guest CRUD operations")
public class GuestController {

  private final GuestService service;

  // <SPEC_FORGE:CONTROLLER:Guest:GENERATED:V1:START>
  @GetMapping
  @PreAuthorize("isAuthenticated()")
  @Operation(summary = "List all Guest records")
  public Page<GuestDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @PreAuthorize("isAuthenticated()")
  @Operation(summary = "Find Guest by ID")
  public ResponseEntity<GuestDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @PreAuthorize("hasRole('ADMIN')")
  @Operation(summary = "Create a new Guest")
  public ResponseEntity<GuestDto> create(@RequestBody GuestDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/guests/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @PreAuthorize("hasRole('ADMIN')")
  @Operation(summary = "Update Guest by ID")
  public ResponseEntity<GuestDto> update(
      @PathVariable UUID id, @RequestBody GuestDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasRole('ADMIN')")
  @Operation(summary = "Delete Guest by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
  // <SPEC_FORGE:CONTROLLER:Guest:GENERATED:V1:END>
}
