package com.spk.service.impl;

import com.spk.model.Kriteria;
import com.spk.repository.KriteriaRepository;
import com.spk.service.KriteriaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KriteriaServiceImpl implements KriteriaService {

    private final KriteriaRepository repo;

    public KriteriaServiceImpl(KriteriaRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Kriteria> findAll() {
        return repo.findAll();
    }

    @SuppressWarnings("null")
    @Override
    public Kriteria findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @SuppressWarnings("null")
    @Override
    public Kriteria save(Kriteria kriteria) {
        return repo.save(kriteria);
    }

    @Override
    public Kriteria update(Long id, Kriteria data) {
        Kriteria k = findById(id);
        if (k == null) return null;

        k.setNama(data.getNama());
        k.setKode(data.getKode());
        k.setBobot(data.getBobot());
        k.setTipe(data.getTipe());

        return repo.save(k);
    }

    @SuppressWarnings("null")
    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
