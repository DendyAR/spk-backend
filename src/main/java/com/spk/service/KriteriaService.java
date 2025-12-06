package com.spk.service;

import com.spk.model.Kriteria;
import java.util.List;

public interface KriteriaService {

    List<Kriteria> findAll();
    Kriteria findById(Long id);
    Kriteria save(Kriteria kriteria);
    Kriteria update(Long id, Kriteria kriteria);
    void delete(Long id);
}
