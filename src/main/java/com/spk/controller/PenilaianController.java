package com.spk.controller;

import java.util.List;

import com.spk.dto.PenilaianRequest;
import com.spk.model.Kriteria;
import com.spk.model.Penilaian;
import com.spk.model.Perawat;
import com.spk.repository.KriteriaRepository;
import com.spk.repository.PenilaianRepository;
import com.spk.repository.PerawatRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/penilaian")
public class PenilaianController {

    private final PenilaianRepository penilaianRepository;
    private final PerawatRepository perawatRepository;
    private final KriteriaRepository kriteriaRepository;

    // 🔥 Constructor injection (WAJIB)
    public PenilaianController(
            PenilaianRepository penilaianRepository,
            PerawatRepository perawatRepository,
            KriteriaRepository kriteriaRepository
    ) {
        this.penilaianRepository = penilaianRepository;
        this.perawatRepository = perawatRepository;
        this.kriteriaRepository = kriteriaRepository;
    }

    @GetMapping
    public List<Penilaian> getAll() {
        return penilaianRepository.findAll();
    }

    @PostMapping
    public Penilaian create(@RequestBody PenilaianRequest request) {

        Perawat perawat = perawatRepository.findById(request.getPerawatId())
                .orElseThrow(() -> new RuntimeException("Perawat tidak ditemukan"));

        Kriteria kriteria = kriteriaRepository.findById(request.getKriteriaId())
                .orElseThrow(() -> new RuntimeException("Kriteria tidak ditemukan"));

        Penilaian penilaian = new Penilaian();
        penilaian.setNilai(request.getNilai());
        penilaian.setPerawat(perawat);
        penilaian.setKriteria(kriteria);

        return penilaianRepository.save(penilaian);
    }

    @PutMapping("/{id}")
    public Penilaian update(@PathVariable Long id, @RequestBody PenilaianRequest request) {

        Penilaian existing = penilaianRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Data penilaian tidak ditemukan"));

        Perawat perawat = perawatRepository.findById(request.getPerawatId())
                .orElseThrow(() -> new RuntimeException("Perawat tidak ditemukan"));

        Kriteria kriteria = kriteriaRepository.findById(request.getKriteriaId())
                .orElseThrow(() -> new RuntimeException("Kriteria tidak ditemukan"));

        existing.setNilai(request.getNilai());
        existing.setPerawat(perawat);
        existing.setKriteria(kriteria);

        return penilaianRepository.save(existing);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        penilaianRepository.deleteById(id);
    }
}
