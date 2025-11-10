package com.example.demo.infrastructure.config.mapper;

import com.example.demo.application.dto.CreatorDto;
import com.example.demo.domain.model.Creator;
import com.example.demo.infrastructure.persistence.entity.CreatorEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

/**
 * MapStruct mapper for Creator entity conversions
 * Generates mapping code at compile time for better performance
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CreatorMapper {
	
	/**
	 * Maps domain model to DTO
	 */
	CreatorDto toDto(Creator creator);
	
	/**
	 * Maps JPA entity to domain model
	 */
	Creator toDomain(CreatorEntity entity);
	
	/**
	 * Maps domain model to JPA entity
	 */
	CreatorEntity toEntity(Creator creator);
}

