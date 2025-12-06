package com.spk.service;

import java.util.List;

import com.spk.model.ProsesPerhitungan;

public interface ProsesPerhitunganCrudService {
    List<ProsesPerhitungan> findAll();
    ProsesPerhitungan findById(Long id);
    ProsesPerhitungan save(ProsesPerhitungan p);
    void delete(Long id);
}
