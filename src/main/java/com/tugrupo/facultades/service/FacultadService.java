package com.tugrupo.facultades.service;

import com.tugrupo.facultades.dto.FacultadDTO;
import java.util.List;

public interface FacultadService {
    FacultadDTO crear(FacultadDTO dto);
    List<FacultadDTO> listar();
    FacultadDTO obtenerPorId(Long id);
    FacultadDTO actualizar(Long id, FacultadDTO dto);
    void eliminar(Long id);
}
