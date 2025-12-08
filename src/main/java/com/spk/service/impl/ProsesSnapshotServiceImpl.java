package com.spk.service.impl;

import com.spk.model.Penilaian;
import com.spk.model.ProsesPerhitungan;
import com.spk.repository.PenilaianRepository;
import com.spk.repository.ProsesPerhitunganRepository;
import com.spk.service.ProsesSnapshotService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProsesSnapshotServiceImpl implements ProsesSnapshotService {

    private final PenilaianRepository penilaianRepo;
    private final ProsesPerhitunganRepository prosesRepo;

    public ProsesSnapshotServiceImpl(
            PenilaianRepository penilaianRepo,
            ProsesPerhitunganRepository prosesRepo
    ) {
        this.penilaianRepo = penilaianRepo;
        this.prosesRepo = prosesRepo;
    }

    @Override
    public void simpanSnapshotProses() {

        // Hapus proses lama
        prosesRepo.deleteAll();

        List<Penilaian> nilai = penilaianRepo.findAll();

        for (Penilaian p : nilai) {
            ProsesPerhitungan pr = new ProsesPerhitungan();
            pr.setPerawat(p.getPerawat());
            pr.setKriteria(p.getKriteria());
            pr.setNilai(p.getNilai());
            prosesRepo.save(pr);
        }
    }
}
