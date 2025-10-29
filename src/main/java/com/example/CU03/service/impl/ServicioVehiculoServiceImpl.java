package com.example.CU03.service.impl;

import com.example.CU03.controller.exceptions.ResourceNotFoundException;
import com.example.CU03.dto.ServicioVehiculoDTO;
import com.example.CU03.entity.Conductor;
import com.example.CU03.entity.ServicioVehiculo;
import com.example.CU03.entity.UbicacionGPS;
import com.example.CU03.entity.Vehiculo;
import com.example.CU03.mapper.EstadoMapper;
import com.example.CU03.mapper.ServicioVehiculoMapper;
import com.example.CU03.repository.ConductorRepository;
import com.example.CU03.repository.EstadoRepository;
import com.example.CU03.repository.ServicioVehiculoRepository;
import com.example.CU03.repository.VehiculoRepository;
import com.example.CU03.service.service.ServicioVehiculoService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ServicioVehiculoServiceImpl implements ServicioVehiculoService {
    private ServicioVehiculoRepository servicioVehiculoRepository;
    private ServicioVehiculoMapper servicioVehiculoMapper;
    private ConductorRepository conductorRepository;
    private VehiculoRepository vehiculoRepository;

    public ServicioVehiculoServiceImpl(ServicioVehiculoMapper servicioVehiculoMapper, ServicioVehiculoRepository servicioVehiculoRepository, ConductorRepository conductorRepository,VehiculoRepository vehiculoRepository){
        this.servicioVehiculoMapper = servicioVehiculoMapper;
        this.servicioVehiculoRepository = servicioVehiculoRepository;
        this.conductorRepository = conductorRepository;
        this.vehiculoRepository = vehiculoRepository;
    }
    @Override
    public ServicioVehiculoDTO create(ServicioVehiculoDTO servicioVehiculoDTO) throws ServiceException {
        if(servicioVehiculoDTO==null){
            throw new IllegalArgumentException("El ServicioVehiculo no puede ser nulo.");
        }
        try {
            ServicioVehiculo servicioVehiculo = servicioVehiculoMapper.toEntity(servicioVehiculoDTO);
            return servicioVehiculoMapper.toDTO(servicioVehiculoRepository.save(servicioVehiculo));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ServicioVehiculoDTO update(Long aLong, ServicioVehiculoDTO servicioVehiculoDTO) throws ServiceException {
        if (aLong == null || servicioVehiculoDTO == null) {
            throw new IllegalArgumentException("El ID y el ServicioVehiculo no pueden ser nulos");
        }
        ServicioVehiculo existente = servicioVehiculoRepository.findById(aLong)
                .orElseThrow(() -> new ResourceNotFoundException("servicioVehiculo no encontrado con ID: " + aLong));


        try {
            if(servicioVehiculoDTO.getConductorId()!=null){
                Conductor conductor = conductorRepository.findById(servicioVehiculoDTO.getConductorId())
                        .orElseThrow(()-> new ResourceNotFoundException("Conductores no encontrado con ID "+aLong));
                existente.setConductorId(conductor);
            }
            if(servicioVehiculoDTO.getVehiculoId()!=null){
                Vehiculo vehiculo = vehiculoRepository.findById(servicioVehiculoDTO.getVehiculoId())
                        .orElseThrow(()-> new ResourceNotFoundException("Vehiculo no encontrado con ID "+aLong));
                existente.setVehiculoId(vehiculo);

            }

            ServicioVehiculo actualizado = servicioVehiculoRepository.save(existente);
            return servicioVehiculoMapper.toDTO(actualizado);

        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ServicioVehiculoDTO findById(Long aLong) throws ServiceException {
        if (aLong == null) {
            throw new IllegalArgumentException("El ID no puede ser nulos");
        }
        ServicioVehiculo existente = servicioVehiculoRepository.findById(aLong)
                .orElseThrow(() -> new ResourceNotFoundException("ServicioVehiculo no encontrado con ID: " + aLong));
        try {
            return servicioVehiculoMapper.toDTO(existente);
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteById(Long aLong) throws ServiceException {
        if (aLong == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }
        ServicioVehiculo existente = servicioVehiculoRepository.findById(aLong)
                .orElseThrow(() -> new ResourceNotFoundException("ServicioVehiculo no encontrado con ID: " + aLong));
        try{
            servicioVehiculoRepository.delete(existente);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ServicioVehiculoDTO> findAll() throws ServiceException {
        List<ServicioVehiculo> servicioVehiculo = servicioVehiculoRepository.findAll();
        if (servicioVehiculo.isEmpty()) {
            throw new ResourceNotFoundException("No se encontraron servicioVehiculo ");
        }

        return servicioVehiculo.stream()
                .map(servicioVehiculoMapper::toDTO)
                .toList();
    }
}