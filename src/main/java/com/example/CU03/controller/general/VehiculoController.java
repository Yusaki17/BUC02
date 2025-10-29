package com.example.CU03.controller.general;

import com.example.CU03.dto.ConductorDTO;
import com.example.CU03.dto.VehiculoDTO;
import com.example.CU03.service.service.ConductorService;
import com.example.CU03.service.service.VehiculoService;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
@RequestMapping("/api/v1/vehiculo")
public class VehiculoController {
    private final VehiculoService vehiculoService;

    public VehiculoController(VehiculoService vehiculoService) {
        this.vehiculoService = vehiculoService;
    }
    @GetMapping
    public ResponseEntity<List<VehiculoDTO>> listAll() throws ServiceException {

        return ResponseEntity.ok(vehiculoService.findAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<VehiculoDTO> read(@PathVariable Long id) throws ServiceException {
        VehiculoDTO vehiculoDTO = vehiculoService.findById(id);
        return ResponseEntity.ok(vehiculoDTO);
    }
    @PostMapping
    public ResponseEntity<VehiculoDTO> create(@RequestBody VehiculoDTO vehiculoDTO) throws ServiceException {
        VehiculoDTO vehiculoDTO1 = vehiculoService.create(vehiculoDTO);
        return new ResponseEntity<>(vehiculoDTO1, HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<VehiculoDTO> update(@PathVariable Long id, @RequestBody VehiculoDTO vehiculoDTO) throws ServiceException {
        VehiculoDTO vehiculoDTO1 = vehiculoService.update(id,vehiculoDTO);
        return ResponseEntity.ok(vehiculoDTO1);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        vehiculoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

