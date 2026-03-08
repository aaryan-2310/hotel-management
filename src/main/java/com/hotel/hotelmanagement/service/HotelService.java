package com.hotel.hotelmanagement.service;

import com.hotel.hotelmanagement.domain.Hotel;
import com.hotel.hotelmanagement.dto.HotelDto;
import com.hotel.hotelmanagement.mapper.HotelMapper;
import com.hotel.hotelmanagement.repository.HotelRepository;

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
public class HotelService {

  private final HotelRepository repository;
  private final HotelMapper mapper;

  // <SPEC_FORGE:SERVICE:Hotel:GENERATED:V1:START>
  public Page<HotelDto> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(mapper::toDto);
    
  }

  public Optional<HotelDto> findById(UUID id) {
    return repository.findById(id).map(mapper::toDto);
  }

  @Transactional
  public HotelDto create(HotelDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<HotelDto> update(UUID id, HotelDto dto) {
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
  // <SPEC_FORGE:SERVICE:Hotel:GENERATED:V1:END>
}
