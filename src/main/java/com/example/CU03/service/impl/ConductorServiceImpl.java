package com.example.CU03.service.impl;

import com.example.CU03.controller.exceptions.ResourceNotFoundException;
import com.example.CU03.dto.ConductorDTO;
import com.example.CU03.entity.Conductor;
import com.example.CU03.entity.ServicioVehiculo;
import com.example.CU03.entity.Tienda;
import com.example.CU03.entity.UbicacionGPS;
import com.example.CU03.mapper.ConductorMapper;
import com.example.CU03.repository.ConductorRepository;
import com.example.CU03.repository.UbicacionGPSRepository;
import com.example.CU03.service.service.ConductorService;
import jakarta.transaction.Transactional;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConductorServiceImpl implements ConductorService {
    private ConductorRepository conductorRepository;
    private ConductorMapper conductorMapper;

    public ConductorServiceImpl(ConductorMapper conductorMapper, ConductorRepository conductorRepository){
        this.conductorMapper = conductorMapper;
        this.conductorRepository = conductorRepository;
    }

    @Override
    public ConductorDTO create(ConductorDTO conductorDTO) throws ServiceException {
        try {
            Conductor conductor = conductorMapper.toEntity(conductorDTO);
            Conductor conductorSaved = conductorRepository.save(conductor);
            return conductorMapper.toDTO(conductorSaved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear Conductor", e);
        }
    }
    @Override
    public ConductorDTO update(Long aLong, ConductorDTO conductorDTO) throws ServiceException {
        try {
            Conductor conductor = conductorRepository.findById(aLong).orElseThrow(() -> new ResourceNotFoundException("Conductor no encontrada"));
            conductor.setTelefono(conductorDTO.getTelefono());
            conductor.setApellido(conductorDTO.getApellido());
            conductor.setTelefono(conductorDTO.getTelefono());
            conductor.setLicencia(conductorDTO.getLicencia());
            Conductor conductorUpdate = conductorRepository.save(conductor);
            return conductorMapper.toDTO(conductorUpdate);
        } catch (ResourceNotFoundException e) {
            throw (e);
        }catch (Exception e) {
            throw new ServiceException("Error al actualizar Conductor",e);
        }
    }
    @Override
    public ConductorDTO findById(Long aLong) throws ServiceException {
        try {
            Conductor tienda = conductorRepository.findById(aLong).orElseThrow(() -> new ResourceNotFoundException("Tienda con ID "+aLong+" no fue encontrada"));
            return conductorMapper.toDTO(tienda);
        } catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al leer Conductor con id " + aLong, e);
        }
    }

    @Override
    public void deleteById(Long aLong) throws ServiceException {
        if (aLong == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }
        Conductor existente = conductorRepository.findById(aLong)
                .orElseThrow(() -> new ResourceNotFoundException("Conductor no encontrado con ID: " + aLong));
        try{
            conductorRepository.delete(existente);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @Override
    public List<ConductorDTO> findAll() throws ServiceException {
        try {
            List<Conductor> conductor = conductorRepository.findAll();
            return conductorMapper.toDTOs(conductor);
        }catch (Exception e) {
            throw new ServiceException("Error al listar los Conductores",e);
        }
    }
}
