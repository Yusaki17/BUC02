package com.example.CU03.service.impl;

import com.example.CU03.controller.exceptions.ResourceNotFoundException;
import com.example.CU03.dto.UbicacionGPSDTO;
import com.example.CU03.entity.*;
import com.example.CU03.mapper.ServicioVehiculoMapper;
import com.example.CU03.mapper.UbicacionGPSMapper;
import com.example.CU03.repository.DetalleServicioRepository;
import com.example.CU03.repository.ServicioVehiculoRepository;
import com.example.CU03.repository.UbicacionGPSRepository;
import com.example.CU03.service.service.UbicacionGPSService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UbicacionGPSServiceImpl implements UbicacionGPSService  {
    private UbicacionGPSRepository ubicacionGPSRepository;
    private UbicacionGPSMapper ubicacionGPSMapper;
    private ServicioVehiculoRepository  servicioVehiculoRepository;
    private DetalleServicioRepository  detalleServicioRepository;

    public UbicacionGPSServiceImpl(UbicacionGPSRepository ubicacionGPSRepository, UbicacionGPSMapper ubicacionGPSMapper, ServicioVehiculoRepository  servicioVehiculoRepository, DetalleServicioRepository  detalleServicioRepository, ServicioVehiculoMapper servicioVehiculoMapper){
    this.ubicacionGPSMapper = ubicacionGPSMapper;
    this.ubicacionGPSRepository = ubicacionGPSRepository;
    this.servicioVehiculoRepository = servicioVehiculoRepository;
    this.detalleServicioRepository = detalleServicioRepository;
    }

    @Override
    public UbicacionGPSDTO create(UbicacionGPSDTO ubicacionGPSDTO) throws ServiceException {
        if(ubicacionGPSDTO==null){
            throw new IllegalArgumentException("la UbicacionGPS no puede ser nulo.");
        }
        try {
            UbicacionGPS ubicacionGPS = ubicacionGPSMapper.toEntity(ubicacionGPSDTO);
            return ubicacionGPSMapper.toDTO(ubicacionGPSRepository.save(ubicacionGPS));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public UbicacionGPSDTO update(Long aLong, UbicacionGPSDTO ubicacionGPSDTO) throws ServiceException {
        if (aLong == null || ubicacionGPSDTO == null) {
            throw new IllegalArgumentException("El ID y el ubicacionGPS no pueden ser nulos");
        }
        UbicacionGPS existente = ubicacionGPSRepository.findById(aLong)
                .orElseThrow(() -> new ResourceNotFoundException("ubicacionGPS no encontrado con ID: " + aLong));


        try {
            if(ubicacionGPSDTO.getServiciovehiculoId()!=null){
                ServicioVehiculo servicioVehiculo = servicioVehiculoRepository.findById(ubicacionGPSDTO.getServiciovehiculoId())
                        .orElseThrow(()-> new ResourceNotFoundException("ServicioVehiculo no encontrado con ID "+aLong));
                existente.setServiciovehiculoId(servicioVehiculo);
            }
            if(ubicacionGPSDTO.getDetalleservicioId()!=null){
                DetalleServicio detalleservicio = detalleServicioRepository.findById(ubicacionGPSDTO.getDetalleservicioId())
                        .orElseThrow(()-> new ResourceNotFoundException("Vehiculo no encontrado con ID "+aLong));
                existente.setDetalleservicioId(detalleservicio);

            }

            UbicacionGPS actualizado = ubicacionGPSRepository.save(existente);
            return ubicacionGPSMapper.toDTO(actualizado);

        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public UbicacionGPSDTO findById(Long aLong) throws ServiceException {
        if (aLong == null) {
            throw new IllegalArgumentException("El ID no puede ser nulos");
        }
        UbicacionGPS existente = ubicacionGPSRepository.findById(aLong)
                .orElseThrow(() -> new ResourceNotFoundException("UbicacionGPS no encontrado con ID: " + aLong));
        try {
            return ubicacionGPSMapper.toDTO(existente);
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteById(Long id) {
        if (aLong == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }
        UbicacionGPS existente = ubicacionGPSRepository.findById(aLong)
                .orElseThrow(() -> new ResourceNotFoundException("UbicacionGPS no encontrado con ID: " + aLong));
        try{
            ubicacionGPSRepository.delete(existente);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @Override
    public List<UbicacionGPSDTO> findAll() throws ServiceException {
        List<UbicacionGPS> ubicacionGPS = ubicacionGPSRepository.findAll();
        if (ubicacionGPS.isEmpty()) {
            throw new ResourceNotFoundException("No se encontraron UbicacionGPS ");
        }

        return ubicacionGPS.stream()
                .map(ubicacionGPSMapper::toDTO)
                .toList();
    }
}
