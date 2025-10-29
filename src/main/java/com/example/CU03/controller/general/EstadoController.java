package com.example.CU03.controller.general;

import com.example.CU03.dto.ConductorDTO;
import com.example.CU03.dto.EstadoDTO;
import com.example.CU03.service.service.ConductorService;
import com.example.CU03.service.service.EstadoService;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
@RequestMapping("/api/v1/estado")
public class EstadoController {
    private final EstadoService estadoService;

    public EstadoController(EstadoService estadoService) {
        this.estadoService = estadoService;
    }
    @GetMapping
    public ResponseEntity<List<EstadoDTO>> listAll() throws ServiceException {

        return ResponseEntity.ok(estadoService.findAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<EstadoDTO> read(@PathVariable Long id) throws ServiceException {
        EstadoDTO estadoDTO = estadoService.findById(id);
        return ResponseEntity.ok(estadoDTO);
    }
    @PostMapping
    public ResponseEntity<EstadoDTO> create(@RequestBody EstadoDTO estadoDTO) throws ServiceException {
        EstadoDTO estadoDTO1 = estadoService.create(estadoDTO);
        return new ResponseEntity<>(estadoDTO1, HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<EstadoDTO> update(@PathVariable Long id, @RequestBody EstadoDTO estadoDTO) throws ServiceException {
        EstadoDTO estadoDTO1 = estadoService.update(id,estadoDTO);
        return ResponseEntity.ok(estadoDTO1);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        estadoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
