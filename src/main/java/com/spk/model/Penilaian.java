package com.spk.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Penilaian {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double nilai;

    @ManyToOne
    @JoinColumn(name = "perawat_id", nullable = false)
    private Perawat perawat;

    @ManyToOne
    @JoinColumn(name = "kriteria_id", nullable = false)
    private Kriteria kriteria;
}

