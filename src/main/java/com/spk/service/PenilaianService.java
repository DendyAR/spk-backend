package com.spk.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.spk.model.Penilaian;
import com.spk.repository.PenilaianRepository;


@Service
public class PenilaianService {

    private final PenilaianRepository penilaianRepository;

    public PenilaianService(PenilaianRepository penilaianRepository) {
        this.penilaianRepository = penilaianRepository;
    }

    public List<Penilaian> getAll() {
        return penilaianRepository.findAll();
    }
}

