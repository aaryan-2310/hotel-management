package com.hotel.hotelmanagement.mapper;

import com.hotel.hotelmanagement.domain.Guest;
import com.hotel.hotelmanagement.dto.GuestDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface GuestMapper {

  GuestDto toDto(Guest entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  Guest toEntity(GuestDto dto);
}
