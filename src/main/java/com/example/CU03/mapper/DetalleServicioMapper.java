package com.example.CU03.mapper;

import com.example.CU03.dto.DetalleServicioDTO;
import com.example.CU03.entity.DetalleServicio;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DetalleServicioMapper extends BaseMapper <DetalleServicio, DetalleServicioDTO>{
    @Mapping(source = "tiendaId.id", target = "tiendaId")
    @Mapping(source = "estadoId.id", target = "estadoId")
    @Mapping(source = "serviciovehiculoId.id", target = "serviciovehiculoId")
    DetalleServicioDTO toDTO(DetalleServicio entity);

    @Mapping(source = "tiendaId", target = "tiendaId.id")
    @Mapping(source = "estadoId", target = "estadoId.id")
    @Mapping(source = "serviciovehiculoId", target = "serviciovehiculoId.id")
    DetalleServicio toEntity(DetalleServicioDTO dto);
}
