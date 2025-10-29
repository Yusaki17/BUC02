package com.example.CU03.controller.general;

import com.example.CU03.dto.ConductorDTO;
import com.example.CU03.dto.DetalleServicioDTO;
import com.example.CU03.service.service.ConductorService;
import com.example.CU03.service.service.DetalleServicioService;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
@RequestMapping("/api/v1/detalleServicio")
public class DetalleServicioController {
    private final DetalleServicioService  detalleServicioService;

    public DetalleServicioController(DetalleServicioService  detalleServicioService) {
        this.detalleServicioService = detalleServicioService;
    }
    @GetMapping
    public ResponseEntity<List<DetalleServicioDTO>> listAll() throws ServiceException {

        return ResponseEntity.ok(detalleServicioService.findAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<DetalleServicioDTO> read(@PathVariable Long id) throws ServiceException {
        DetalleServicioDTO detalleServicioDTO = detalleServicioService.findById(id);
        return ResponseEntity.ok(detalleServicioDTO);
    }
    @PostMapping
    public ResponseEntity<DetalleServicioDTO> create(@RequestBody DetalleServicioDTO detalleServicioDTO) throws ServiceException {
        DetalleServicioDTO detalleServicioDTO1 = detalleServicioService.create(detalleServicioDTO);
        return new ResponseEntity<>(detalleServicioDTO1, HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<DetalleServicioDTO> update(@PathVariable Long id, @RequestBody DetalleServicioDTO detalleServicioDTO) throws ServiceException {
        DetalleServicioDTO detalleServicioDTO1 = detalleServicioService.update(id,detalleServicioDTO);
        return ResponseEntity.ok(detalleServicioDTO1);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        detalleServicioService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

