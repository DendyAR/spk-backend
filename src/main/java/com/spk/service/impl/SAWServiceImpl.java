package com.spk.service.impl;

import com.spk.model.HasilPerhitungan;
import com.spk.model.Kriteria;
import com.spk.model.Perawat;
import com.spk.repository.KriteriaRepository;
import com.spk.repository.PerawatRepository;
import com.spk.service.SawService;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SawServiceImpl implements SawService {

    private final PerawatRepository perawatRepo;
    private final KriteriaRepository kriteriaRepo;

    public SawServiceImpl(PerawatRepository perawatRepo, KriteriaRepository kriteriaRepo) {
        this.perawatRepo = perawatRepo;
        this.kriteriaRepo = kriteriaRepo;
    }

    @Override
    public List<HasilPerhitungan> hitungSaw(Map<Long, Map<Long, Double>> normalisasi) {

        List<Kriteria> kriterias = kriteriaRepo.findAll();

        double totalBobot = kriterias.stream()
                .mapToDouble(Kriteria::getBobot)
                .sum();

        Map<Long, Double> bobotMap = new HashMap<>();
        for (Kriteria k : kriterias) {
            bobotMap.put(k.getId(), k.getBobot() / totalBobot);
        }

        List<HasilPerhitungan> hasil = new ArrayList<>();

        for (Long perawatId : normalisasi.keySet()) {

            Perawat p = perawatRepo.findById(perawatId).orElse(null);
            if (p == null) continue;

            Map<Long, Double> row = normalisasi.get(perawatId);
            double total = 0.0;

            for (Kriteria k : kriterias) {
                total += row.get(k.getId()) * bobotMap.get(k.getId());
            }

            HasilPerhitungan hp = new HasilPerhitungan();
            hp.setPerawat(p);
            hp.setNilaiPreferensi(total);

            hasil.add(hp);
        }

        hasil.sort((a, b) -> Double.compare(b.getNilaiPreferensi(), a.getNilaiPreferensi()));

        int rank = 1;
        for (HasilPerhitungan h : hasil) {
            h.setRanking(rank++);
        }

        return hasil;
    }
}
