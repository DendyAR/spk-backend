package com.spk.service.impl;

import com.spk.dto.NormalisasiResult;
import com.spk.model.Kriteria;
import com.spk.model.Penilaian;
import com.spk.model.Perawat;
import com.spk.repository.KriteriaRepository;
import com.spk.repository.PenilaianRepository;
import com.spk.repository.PerawatRepository;
import com.spk.service.NormalisasiService;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class NormalisasiServiceImpl implements NormalisasiService {

    private final PenilaianRepository penilaianRepo;
    private final PerawatRepository perawatRepo;
    private final KriteriaRepository kriteriaRepo;

    public NormalisasiServiceImpl(
            PenilaianRepository penilaianRepo,
            PerawatRepository perawatRepo,
            KriteriaRepository kriteriaRepo
    ) {
        this.penilaianRepo = penilaianRepo;
        this.perawatRepo = perawatRepo;
        this.kriteriaRepo = kriteriaRepo;
    }

    @Override
    public NormalisasiResult hitungNormalisasi() {

        List<Perawat> perawats = perawatRepo.findAll();
        List<Kriteria> kriterias = kriteriaRepo.findAll();
        List<Penilaian> penilaians = penilaianRepo.findAll();

        // -----------------------------------------
        // 1. Bentuk nilai per perawat
        // -----------------------------------------
        Map<Long, Map<Long, Double>> nilaiMap = new HashMap<>();

        for (Penilaian p : penilaians) {
            nilaiMap
                    .computeIfAbsent(p.getPerawat().getId(), x -> new HashMap<>())
                    .put(p.getKriteria().getId(), p.getNilai());
        }

        // -----------------------------------------
        // 2. Cek perawat valid (punya semua nilai)
        // -----------------------------------------
        List<Long> perawatValid = new ArrayList<>();
        List<String> skipped = new ArrayList<>();

        for (Perawat p : perawats) {
            Map<Long, Double> nilaiP = nilaiMap.get(p.getId());

            if (nilaiP == null || nilaiP.size() != kriterias.size()) {
                skipped.add(p.getNama());
            } else {
                perawatValid.add(p.getId());
            }
        }

        // -----------------------------------------
        // 3. Hitung normalisasi SAW
        // -----------------------------------------
        Map<Long, Map<Long, Double>> normalisasi = new HashMap<>();

        for (Kriteria k : kriterias) {

            double max = penilaians.stream()
                    .filter(n -> n.getKriteria().getId().equals(k.getId()))
                    .mapToDouble(Penilaian::getNilai)
                    .max().orElse(1);

            double min = penilaians.stream()
                    .filter(n -> n.getKriteria().getId().equals(k.getId()))
                    .mapToDouble(Penilaian::getNilai)
                    .min().orElse(1);

            for (Long pid : perawatValid) {

                double nilai = nilaiMap.get(pid).get(k.getId());

                double norm = "benefit".equalsIgnoreCase(k.getTipe())
                            ? (max == 0 ? 0 : nilai / max)
                            : (nilai == 0 ? 1 : min / nilai);  // cost


                normalisasi
                        .computeIfAbsent(pid, x -> new HashMap<>())
                        .put(k.getId(), norm);
            }
        }

        return new NormalisasiResult(normalisasi, skipped);
    }
}
