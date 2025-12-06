package com.spk.service.impl;

import com.spk.model.HasilPerhitungan;
import com.spk.repository.HasilPerhitunganRepository;
import com.spk.service.HasilPerhitunganService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HasilPerhitunganServiceImpl implements HasilPerhitunganService {

    private final HasilPerhitunganRepository repo;

    public HasilPerhitunganServiceImpl(HasilPerhitunganRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<HasilPerhitungan> findAll() {
        return repo.findAll();
    }

    @SuppressWarnings("null")
    @Override
    public HasilPerhitungan save(HasilPerhitungan h) {
        return repo.save(h);
    }

    @SuppressWarnings("null")
    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
