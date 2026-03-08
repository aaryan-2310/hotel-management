package com.hotel.hotelmanagement.service;

import com.hotel.hotelmanagement.domain.Room;
import com.hotel.hotelmanagement.dto.RoomDto;
import com.hotel.hotelmanagement.mapper.RoomMapper;
import com.hotel.hotelmanagement.repository.RoomRepository;
import com.hotel.hotelmanagement.service.RoomService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RoomServiceTest {

  @Mock private RoomRepository repository;
  @Mock private RoomMapper mapper;
  @InjectMocks private RoomService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new Room();
    var dto = new RoomDto();
    when(repository.findAll(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
