package com.spk.service.impl;

import com.spk.model.Perawat;
import com.spk.repository.PerawatRepository;
import com.spk.service.PerawatService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PerawatServiceImpl implements PerawatService {

    private final PerawatRepository perawatRepository;

    public PerawatServiceImpl(PerawatRepository perawatRepository) {
        this.perawatRepository = perawatRepository;
    }

    @Override
    public List<Perawat> findAll() {
        return perawatRepository.findAll();
    }

    @SuppressWarnings("null")
    @Override
    public Perawat findById(Long id) {
        return perawatRepository.findById(id).orElse(null);
    }

    @SuppressWarnings("null")
    @Override
    public Perawat save(Perawat perawat) {
        return perawatRepository.save(perawat);
    }

    @Override
    public Perawat update(Long id, Perawat newData) {
        Perawat p = findById(id);
        if (p == null) return null;

        p.setNama(newData.getNama());
        p.setNip(newData.getNip());
        p.setAlamat(newData.getAlamat());
        p.setTelp(newData.getTelp());

        return perawatRepository.save(p);
    }

    @SuppressWarnings("null")
    @Override
    public void delete(Long id) {
        perawatRepository.deleteById(id);
    }
}
