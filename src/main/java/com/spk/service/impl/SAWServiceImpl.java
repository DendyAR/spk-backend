package com.spk.service.impl;

import com.spk.model.*;
import com.spk.repository.*;
import com.spk.service.SAWService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SAWServiceImpl implements SAWService {

    private final PerawatRepository perawatRepo;
    private final KriteriaRepository kriteriaRepo;
    private final ProsesPerhitunganRepository prosesRepo;
    private final HasilPerhitunganRepository hasilRepo;

    @Override
    @Transactional
    public List<HasilPerhitungan> runPerhitungan() {
        // Ambil data
        List<Perawat> perawats = perawatRepo.findAll();
        List<Kriteria> kriterias = kriteriaRepo.findAll();
        List<ProsesPerhitungan> prosesAll = prosesRepo.findAll();

        // Jika tidak ada data, kembalikan list kosong
        if (perawats.isEmpty() || kriterias.isEmpty() || prosesAll.isEmpty()) {
            // bisa juga clear hasil sebelumnya
            hasilRepo.deleteAll();
            return Collections.emptyList();
        }

        // Hitung max dan min per kriteria
        Map<Long, Double> maxPerKriteria = new HashMap<>();
        Map<Long, Double> minPerKriteria = new HashMap<>();

        for (Kriteria k : kriterias) {
            double max = prosesAll.stream()
                    .filter(p -> p.getKriteria() != null && Objects.equals(p.getKriteria().getId(), k.getId()))
                    .mapToDouble(ProsesPerhitungan::getNilai)
                    .max().orElse(0.0);

            double min = prosesAll.stream()
                    .filter(p -> p.getKriteria() != null && Objects.equals(p.getKriteria().getId(), k.getId()))
                    .mapToDouble(ProsesPerhitungan::getNilai)
                    .min().orElse(0.0);

            // Jangan biarkan max/min = 0 untuk menghindari division by zero.
            // Namun jika semua nilai 0, kita tetap simpan 0 sehingga normalisasi jadi 0.
            maxPerKriteria.put(k.getId(), max);
            minPerKriteria.put(k.getId(), min);
        }

        // Index prosesAll untuk lookup cepat: Map<perawatId, Map<kriteriaId, nilai>>
        Map<Long, Map<Long, Double>> nilaiMap = new HashMap<>();
        for (ProsesPerhitungan p : prosesAll) {
            if (p.getPerawat() == null || p.getKriteria() == null) continue;
            Long pid = p.getPerawat().getId();
            Long kid = p.getKriteria().getId();
            nilaiMap.computeIfAbsent(pid, __ -> new HashMap<>()).put(kid, p.getNilai());
        }

        // Hitung nilai preferensi untuk setiap perawat
        Map<Perawat, Double> hasilPreferensi = new HashMap<>();

        for (Perawat perawat : perawats) {
            double total = 0.0;
            Map<Long, Double> nilaiByK = nilaiMap.getOrDefault(perawat.getId(), Collections.emptyMap());

            for (Kriteria k : kriterias) {
                Double rawNilai = nilaiByK.getOrDefault(k.getId(), 0.0);
                double rij = 0.0;

                double max = maxPerKriteria.getOrDefault(k.getId(), 0.0);
                double min = minPerKriteria.getOrDefault(k.getId(), 0.0);

                if ("benefit".equalsIgnoreCase(k.getTipe())) {
                    // jika max == 0 -> result 0
                    rij = (max > 0) ? (rawNilai / max) : 0.0;
                } else { // cost
                    // jika rawNilai == 0 maka set rij = 0 (menghindari div by zero)
                    rij = (rawNilai > 0 && min > 0) ? (min / rawNilai) : 0.0;
                }

                double bobot = (k.getBobot() != null) ? k.getBobot() : 0.0;
                total += bobot * rij;
            }
            hasilPreferensi.put(perawat, total);
        }

        // Hapus hasil lama
        hasilRepo.deleteAll();

        // Urutkan perawat berdasarkan nilaiPreferensi desc -> ranking
        List<Map.Entry<Perawat, Double>> sorted = hasilPreferensi.entrySet().stream()
                .sorted(Map.Entry.<Perawat, Double>comparingByValue(Comparator.reverseOrder()))
                .collect(Collectors.toList());

        List<HasilPerhitungan> savedResults = new ArrayList<>();
        int rank = 1;
        for (Map.Entry<Perawat, Double> e : sorted) {
            Perawat p = e.getKey();
            Double score = e.getValue();

            HasilPerhitungan h = new HasilPerhitungan();
            h.setPerawat(p);
            h.setNilaiPreferensi(score);
            h.setRanking(rank++);

            HasilPerhitungan saved = hasilRepo.save(h);
            savedResults.add(saved);
        }

        return savedResults;
    }
}
