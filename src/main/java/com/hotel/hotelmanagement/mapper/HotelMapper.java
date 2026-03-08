package com.hotel.hotelmanagement.mapper;

import com.hotel.hotelmanagement.domain.Hotel;
import com.hotel.hotelmanagement.dto.HotelDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface HotelMapper {

  HotelDto toDto(Hotel entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  Hotel toEntity(HotelDto dto);
}
