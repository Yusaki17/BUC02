package com.example.CU03.service.impl;

import com.example.CU03.controller.exceptions.ResourceNotFoundException;
import com.example.CU03.dto.VehiculoDTO;
import com.example.CU03.entity.DetalleServicio;
import com.example.CU03.entity.UbicacionGPS;
import com.example.CU03.service.service.VehiculoService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class VehiculoServiceImpl implements VehiculoService {
    @Override
    public VehiculoDTO create(VehiculoDTO vehiculoDTO) throws ServiceException {
        try {
            UbicacionGPS ubicacionGPS = ubicacionGPSMapper.toEntity(ubicacionGPSDTO);
            UbicacionGPS ubicacionGPSSaved = ubicacionGPSRepository.save(ubicacionGPS);
            return ubicacionGPSMapper.toDTO(ubicacionGPSSaved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear ubicacionGPS", e);
        }
    }

    @Override
    public VehiculoDTO update(Long aLong, VehiculoDTO vehiculoDTO) throws ServiceException {
        try {
            UbicacionGPS ubicacionGPS = ubicacionGPSRepository.findById(aLong).orElseThrow(() -> new ResourceNotFoundException("UbicacionGPS no encontrada"));
            ubicacionGPS.setDistrito(ubicacionGPSDTO.getDistrito());
            ubicacionGPS.setCordenadas(ubicacionGPSDTO.getCordenadas());
            ubicacionGPS.setDireccion(ubicacionGPSDTO.getDireccion());
            UbicacionGPS ubicacionGPSUpdate = ubicacionGPSRepository.save(ubicacionGPS);
            return ubicacionGPSMapper.toDTO(ubicacionGPSUpdate);
        } catch (ResourceNotFoundException e) {
            throw (e);
        }catch (Exception e) {
            throw new ServiceException("Error al actualizar UbicacionGPS",e);
        }
    }

    @Override
    public VehiculoDTO findById(Long aLong) throws ServiceException {
        try {
            UbicacionGPS ubicacionGPS = ubicacionGPSRepository.findById(aLong).orElseThrow(() -> new ResourceNotFoundException("UbicacionGPS con ID "+aLong+" no fue encontrada"));
            return ubicacionGPSMapper.toDTO(ubicacionGPS);
        } catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al leer el UbicacionGPS con id " + aLong, e);
        }
    }

    @Override
    public void deleteById(Long aLong) throws ServiceException {
        if (aLong == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }
        DetalleServicio existente = reporteRepository.findById(aLong)
                .orElseThrow(() -> new ResourceNotFoundException("reporte no encontrado con ID: " + aLong));
        try{
            reporteRepository.delete(existente);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @Override
    public List<VehiculoDTO> findAll() throws ServiceException {
        try {
            List<UbicacionGPS> ubicacionGPS = ubicacionGPSRepository.findAll();
            return ubicacionGPSMapper.toDTOs(ubicacionGPS);
        }catch (Exception e) {
            throw new ServiceException("Error al listar los UbicacionGPS",e);
        }
    }
}