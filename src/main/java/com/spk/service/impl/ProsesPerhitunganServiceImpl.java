package com.spk.service.impl;

import com.spk.model.HasilPerhitungan;
import com.spk.model.Kriteria;
import com.spk.model.Penilaian;
import com.spk.model.Perawat;
import com.spk.repository.HasilPerhitunganRepository;
import com.spk.repository.KriteriaRepository;
import com.spk.repository.PenilaianRepository;
import com.spk.repository.PerawatRepository;
import com.spk.service.ProsesPerhitunganService;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ProsesPerhitunganServiceImpl implements ProsesPerhitunganService {

    private final PenilaianRepository penilaianRepo;
    private final PerawatRepository perawatRepo;
    private final KriteriaRepository kriteriaRepo;
    private final HasilPerhitunganRepository hasilRepo;

    public ProsesPerhitunganServiceImpl(
            PenilaianRepository penilaianRepo,
            PerawatRepository perawatRepo,
            KriteriaRepository kriteriaRepo,
            HasilPerhitunganRepository hasilRepo
    ) {
        this.penilaianRepo = penilaianRepo;
        this.perawatRepo = perawatRepo;
        this.kriteriaRepo = kriteriaRepo;
        this.hasilRepo = hasilRepo;
    }

    @Override
    public Map<String, Object> hitungSaw() {

        List<Perawat> perawats = perawatRepo.findAll();
        List<Kriteria> kriterias = kriteriaRepo.findAll();

        // Ambil nilai penilaian dari DB
        List<Penilaian> penilaians = penilaianRepo.findAll();

        Map<Long, Map<Long, Double>> normalisasi = new HashMap<>();

        // NORMALISASI SAW
        for (Kriteria k : kriterias) {
            double max = penilaians.stream()
                    .filter(n -> n.getKriteria().getId().equals(k.getId()))
                    .mapToDouble(Penilaian::getNilai)
                    .max().orElse(1);

            for (Perawat w : perawats) {
                double nilai = penilaians.stream()
                        .filter(n -> n.getPerawat().getId().equals(w.getId()) &&
                                     n.getKriteria().getId().equals(k.getId()))
                        .mapToDouble(Penilaian::getNilai)
                        .findFirst().orElse(0);

                double norm = nilai / max;

                normalisasi
                        .computeIfAbsent(w.getId(), x -> new HashMap<>())
                        .put(k.getId(), norm);
            }
        }

        // HITUNG NILAI PREFERENSI
        hasilRepo.deleteAll();
        List<HasilPerhitungan> hasilList = new ArrayList<>();

        for (Perawat p : perawats) {
            double total = 0;

            for (Kriteria k : kriterias) {
                double n = normalisasi.get(p.getId()).get(k.getId());
                total += n * k.getBobot();
            }

            HasilPerhitungan hp = new HasilPerhitungan();
            hp.setPerawat(p);
            hp.setNilaiPreferensi(total);
            hasilList.add(hp);
        }

        // RANKING
        hasilList.sort((a, b) -> Double.compare(b.getNilaiPreferensi(), a.getNilaiPreferensi()));

        int r = 1;
        for (HasilPerhitungan h : hasilList) {
            h.setRanking(r++);
        }

        hasilRepo.saveAll(hasilList);

        Map<String, Object> resp = new HashMap<>();
        resp.put("hasil", hasilList);
        resp.put("normalisasi", normalisasi);

        return resp;
    }
}
