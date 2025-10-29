package com.example.CU03.service.impl;

import com.example.CU03.controller.exceptions.ResourceNotFoundException;
import com.example.CU03.dto.ServicioVehiculoDTO;
import com.example.CU03.entity.Conductor;
import com.example.CU03.entity.ServicioVehiculo;
import com.example.CU03.entity.UbicacionGPS;
import com.example.CU03.service.service.ServicioVehiculoService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ServicioVehiculoServiceImpl implements ServicioVehiculoService {
    @Override
    public ServicioVehiculoDTO create(ServicioVehiculoDTO servicioVehiculoDTO) throws ServiceException {
        if(registroDTO==null){
            throw new IllegalArgumentException("El ServicioVehiculo no puede ser nulo.");
        }
        try {
            ServicioVehiculo servicioVehiculo = registroMapper.toEntity(registroDTO);
            return registroMapper.toDTO(registroRepository.save(servicioVehiculo));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ServicioVehiculoDTO update(Long aLong, ServicioVehiculoDTO servicioVehiculoDTO) throws ServiceException {
        if (aLong == null || registroDTO == null) {
            throw new IllegalArgumentException("El ID y el ServicioVehiculo no pueden ser nulos");
        }
        ServicioVehiculo existente = registroRepository.findById(aLong)
                .orElseThrow(() -> new ResourceNotFoundException("ServicioVehiculo no encontrado con ID: " + aLong));


        try {
            if(registroDTO.getConductorId()!=null){
                Conductor conductor = conductorRepository.findById(registroDTO.getConductorId())
                        .orElseThrow(()-> new ResourceNotFoundException("Conductores no encontrado con ID "+aLong));
                existente.setConductorId(conductor);
            }
            if(registroDTO.getUbicacionGPSId()!=null){
                UbicacionGPS ubicacionGPS = ubicacionGPSRepository.findById(registroDTO.getUbicacionGPSId())
                        .orElseThrow(()-> new ResourceNotFoundException("UbicacionGPS no encontrado con ID "+aLong));
                existente.setUbicacionGPSId(ubicacionGPS);

            }

            ServicioVehiculo actualizado = registroRepository.save(existente);
            return registroMapper.toDTO(actualizado);

        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ServicioVehiculoDTO findById(Long aLong) throws ServiceException {
        if (aLong == null) {
            throw new IllegalArgumentException("El ID no puede ser nulos");
        }
        ServicioVehiculo existente = registroRepository.findById(aLong)
                .orElseThrow(() -> new ResourceNotFoundException("ServicioVehiculo no encontrado con ID: " + aLong));
        try {
            return registroMapper.toDTO(existente);
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteById(Long aLong) throws ServiceException {
        if (aLong == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }
        ServicioVehiculo existente = registroRepository.findById(aLong)
                .orElseThrow(() -> new ResourceNotFoundException("ServicioVehiculo no encontrado con ID: " + aLong));
        try{
            registroRepository.delete(existente);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ServicioVehiculoDTO> findAll() throws ServiceException {
        List<ServicioVehiculo> servicioVehiculo = registroRepository.findAll();
        if (servicioVehiculo.isEmpty()) {
            throw new ResourceNotFoundException("No se encontraron registros ");
        }

        return servicioVehiculo.stream()
                .map(registroMapper::toDTO)
                .toList();
    }
}