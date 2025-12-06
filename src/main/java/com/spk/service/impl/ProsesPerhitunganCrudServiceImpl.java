package com.spk.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.spk.model.ProsesPerhitungan;
import com.spk.repository.ProsesPerhitunganRepository;
import com.spk.service.ProsesPerhitunganCrudService;

@Service
public class ProsesPerhitunganCrudServiceImpl implements ProsesPerhitunganCrudService {

    private final ProsesPerhitunganRepository repo;

    public ProsesPerhitunganCrudServiceImpl(ProsesPerhitunganRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<ProsesPerhitungan> findAll() {
        return repo.findAll();
    }

    @Override
    public ProsesPerhitungan findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public ProsesPerhitungan save(ProsesPerhitungan p) {
        return repo.save(p);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}

