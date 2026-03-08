package com.hotel.hotelmanagement.service;

import com.hotel.hotelmanagement.domain.Guest;
import com.hotel.hotelmanagement.dto.GuestDto;
import com.hotel.hotelmanagement.mapper.GuestMapper;
import com.hotel.hotelmanagement.repository.GuestRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GuestService {

  private final GuestRepository repository;
  private final GuestMapper mapper;

  // <SPEC_FORGE:SERVICE:Guest:GENERATED:V1:START>
  public Page<GuestDto> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(mapper::toDto);
    
  }

  public Optional<GuestDto> findById(UUID id) {
    return repository.findById(id).map(mapper::toDto);
  }

  @Transactional
  public GuestDto create(GuestDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<GuestDto> update(UUID id, GuestDto dto) {
    return repository.findById(id)
        .map(existing -> {
          mapper.toDto(existing); // merge fields here
          return mapper.toDto(repository.save(existing));
        });
  }

  @Transactional
  public boolean delete(UUID id) {
    if (!repository.existsById(id)) return false;
    repository.deleteById(id);
    return true;
  }
  // <SPEC_FORGE:SERVICE:Guest:GENERATED:V1:END>
}
