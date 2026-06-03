package com.tugrupo.facultades.service.impl;

import com.tugrupo.facultades.dto.FacultadDTO;
import com.tugrupo.facultades.exception.ResourceNotFoundException;
import com.tugrupo.facultades.model.entity.Facultad;
import com.tugrupo.facultades.repository.FacultadRepository;
import com.tugrupo.facultades.service.FacultadService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FacultadServiceImpl implements FacultadService {

    private final FacultadRepository facultadRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public FacultadDTO crear(FacultadDTO dto) {
        Facultad facultad = modelMapper.map(dto, Facultad.class);
        facultad = facultadRepository.save(facultad);
        return modelMapper.map(facultad, FacultadDTO.class);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FacultadDTO> listar() {
        return facultadRepository.findAll()
                .stream()
                .map(f -> modelMapper.map(f, FacultadDTO.class))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public FacultadDTO obtenerPorId(Long id) {
        Facultad facultad = facultadRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Facultad no encontrada con id: " + id));
        return modelMapper.map(facultad, FacultadDTO.class);
    }

    @Override
    @Transactional
    public FacultadDTO actualizar(Long id, FacultadDTO dto) {
        Facultad facultad = facultadRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Facultad no encontrada con id: " + id));
        facultad.setNombre(dto.getNombre());
        facultad.setDecano(dto.getDecano());
        facultad.setUbicacion(dto.getUbicacion());
        return modelMapper.map(facultadRepository.save(facultad), FacultadDTO.class);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        if (!facultadRepository.existsById(id)) {
            throw new ResourceNotFoundException("Facultad no encontrada con id: " + id);
        }
        facultadRepository.deleteById(id);
    }
}
