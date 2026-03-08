package com.hotel.hotelmanagement.mapper;

import com.hotel.hotelmanagement.domain.Room;
import com.hotel.hotelmanagement.dto.RoomDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface RoomMapper {

  RoomDto toDto(Room entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  Room toEntity(RoomDto dto);
}
