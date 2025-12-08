package com.spk.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spk.repository.KriteriaRepository;
import com.spk.repository.PenilaianRepository;
import com.spk.repository.PerawatRepository;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final PerawatRepository perawatRepo;
    private final KriteriaRepository kriteriaRepo;
    private final PenilaianRepository penilaianRepo;

    public DashboardController(
            PerawatRepository perawatRepo,
            KriteriaRepository kriteriaRepo,
            PenilaianRepository penilaianRepo
    ) {
        this.perawatRepo = perawatRepo;
        this.kriteriaRepo = kriteriaRepo;
        this.penilaianRepo = penilaianRepo;
    }

    @GetMapping("/summary")
    public Map<String, Object> getSummary() {
        long perawat = perawatRepo.count();
        long kriteria = kriteriaRepo.count();
        long penilaian = penilaianRepo.count();

        return Map.of(
                "perawat", perawat,
                "kriteria", kriteria,
                "penilaian", penilaian
        );
    }
}

