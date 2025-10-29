package com.example.CU03.mapper;

import com.example.CU03.dto.TiendaDTO;
import com.example.CU03.entity.Tienda;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TiendaMapper extends BaseMapper<Tienda, TiendaDTO>{
}
