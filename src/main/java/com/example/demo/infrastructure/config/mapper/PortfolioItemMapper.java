package com.example.demo.infrastructure.config.mapper;

import com.example.demo.application.dto.PortfolioItemDto;
import com.example.demo.domain.model.PortfolioItem;
import com.example.demo.infrastructure.persistence.entity.PortfolioItemEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

/**
 * MapStruct mapper for PortfolioItem entity conversions
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PortfolioItemMapper {
	
	PortfolioItemDto toDto(PortfolioItem item);
	
	PortfolioItem toDomain(PortfolioItemEntity entity);
	
	PortfolioItemEntity toEntity(PortfolioItem item);
}

