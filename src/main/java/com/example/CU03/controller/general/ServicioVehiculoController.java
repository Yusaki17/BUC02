package com.example.CU03.controller.general;

import com.example.CU03.dto.ConductorDTO;
import com.example.CU03.dto.ServicioVehiculoDTO;
import com.example.CU03.service.service.ConductorService;
import com.example.CU03.service.service.ServicioVehiculoService;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
@RequestMapping("/api/v1/servicioVehiculo")
public class ServicioVehiculoController {
    private final ServicioVehiculoService servicioVehiculoService;

    public ServicioVehiculoController(ServicioVehiculoService servicioVehiculoService) {
        this.servicioVehiculoService = servicioVehiculoService;
    }
    @GetMapping
    public ResponseEntity<List<ServicioVehiculoDTO>> listAll() throws ServiceException {

        return ResponseEntity.ok(servicioVehiculoService.findAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<ServicioVehiculoDTO> read(@PathVariable Long id) throws ServiceException {
        ServicioVehiculoDTO servicioVehiculoDTO = servicioVehiculoService.findById(id);
        return ResponseEntity.ok(servicioVehiculoDTO);
    }
    @PostMapping
    public ResponseEntity<ServicioVehiculoDTO> create(@RequestBody ServicioVehiculoDTO servicioVehiculoDTO) throws ServiceException {
        ServicioVehiculoDTO servicioVehiculoDTO1 = servicioVehiculoService.create(servicioVehiculoDTO);
        return new ResponseEntity<>(servicioVehiculoDTO1, HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<ServicioVehiculoDTO> update(@PathVariable Long id, @RequestBody ServicioVehiculoDTO servicioVehiculoDTO) throws ServiceException {
        ServicioVehiculoDTO servicioVehiculoDTO1 = servicioVehiculoService.update(id,servicioVehiculoDTO);
        return ResponseEntity.ok(servicioVehiculoDTO1);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        servicioVehiculoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
