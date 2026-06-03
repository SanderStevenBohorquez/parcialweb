package com.tugrupo.facultades.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "facultades")
@Getter
@Setter
public class Facultad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String decano;

    @Column(nullable = false)
    private String ubicacion;

    @OneToMany(mappedBy = "facultad", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<ProgramaAcademico> programas = new ArrayList<>();
}
