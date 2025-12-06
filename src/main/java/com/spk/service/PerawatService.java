package com.spk.service;

import com.spk.model.Perawat;
import java.util.List;

public interface PerawatService {

    List<Perawat> findAll();
    Perawat findById(Long id);
    Perawat save(Perawat perawat);
    Perawat update(Long id, Perawat perawat);
    void delete(Long id);
}
