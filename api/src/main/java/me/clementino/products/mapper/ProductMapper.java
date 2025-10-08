package me.clementino.products.mapper;

import me.clementino.products.dto.ProductResponseDTO;
import me.clementino.products.entity.ProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

/**
 * MapStruct mapper for Product entity to DTO conversion
 * 
 * Educational: MapStruct generates mapping code at compile time
 * providing better performance than reflection-based mappers
 * 
 * @Mapper annotation with componentModel = "spring" creates a Spring bean
 * 
 * Reference: https://mapstruct.org/documentation/stable/reference/html/
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductMapper {

    /**
     * Convert ProductEntity to ProductResponseDTO
     * Educational: MapStruct automatically maps fields with same names
     */
    ProductResponseDTO toResponseDTO(final ProductEntity entity);

    /**
     * Convert list of ProductEntity to list of ProductResponseDTO
     * Educational: MapStruct automatically handles collection mapping
     */
    List<ProductResponseDTO> toResponseDTOList(final List<ProductEntity> entities);
}
