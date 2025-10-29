package com.example.CU03.mapper;

import com.example.CU03.dto.EstadoDTO;
import com.example.CU03.entity.Estado;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EstadoMapper extends BaseMapper<Estado, EstadoDTO>{
}
