package com.example.demo.infrastructure.config.mapper;

import com.example.demo.application.dto.AnalyticsDto;
import com.example.demo.domain.model.Analytics;
import com.example.demo.infrastructure.persistence.entity.AnalyticsEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

/**
 * MapStruct mapper for Analytics entity conversions
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface AnalyticsMapper {
	
	AnalyticsDto toDto(Analytics analytics);
	
	Analytics toDomain(AnalyticsEntity entity);
	
	AnalyticsEntity toEntity(Analytics analytics);
}

