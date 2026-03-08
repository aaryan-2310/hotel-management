package com.hotel.hotelmanagement.controller;

import com.hotel.hotelmanagement.dto.RoomDto;
import com.hotel.hotelmanagement.service.RoomService;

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
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
@Tag(name = "Room", description = "Room CRUD operations")
public class RoomController {

  private final RoomService service;

  // <SPEC_FORGE:CONTROLLER:Room:GENERATED:V1:START>
  @GetMapping
  @PreAuthorize("isAuthenticated()")
  @Operation(summary = "List all Room records")
  public Page<RoomDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @PreAuthorize("isAuthenticated()")
  @Operation(summary = "Find Room by ID")
  public ResponseEntity<RoomDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @PreAuthorize("hasRole('ADMIN')")
  @Operation(summary = "Create a new Room")
  public ResponseEntity<RoomDto> create(@RequestBody RoomDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/rooms/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @PreAuthorize("hasRole('ADMIN')")
  @Operation(summary = "Update Room by ID")
  public ResponseEntity<RoomDto> update(
      @PathVariable UUID id, @RequestBody RoomDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasRole('ADMIN')")
  @Operation(summary = "Delete Room by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
  // <SPEC_FORGE:CONTROLLER:Room:GENERATED:V1:END>
}
