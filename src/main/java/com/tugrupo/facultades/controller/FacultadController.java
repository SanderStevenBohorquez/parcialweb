package com.tugrupo.facultades.controller;

import com.tugrupo.facultades.dto.ApiResponse;
import com.tugrupo.facultades.dto.FacultadDTO;
import com.tugrupo.facultades.service.FacultadService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/facultades")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class FacultadController {

    private final FacultadService facultadService;

    @PostMapping
    public ResponseEntity<ApiResponse<FacultadDTO>> crear(@RequestBody FacultadDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true, "Facultad creada", facultadService.crear(dto)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<FacultadDTO>>> listar() {
        return ResponseEntity.ok(new ApiResponse<>(true, "Facultades obtenidas", facultadService.listar()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<FacultadDTO>> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse<>(true, "Facultad encontrada", facultadService.obtenerPorId(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<FacultadDTO>> actualizar(@PathVariable Long id, @RequestBody FacultadDTO dto) {
        return ResponseEntity.ok(new ApiResponse<>(true, "Facultad actualizada", facultadService.actualizar(id, dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
        facultadService.eliminar(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Facultad eliminada", null));
    }
}
