package com.spk.controller;

import com.spk.model.HasilPerhitungan;
import com.spk.service.NormalisasiService;
import com.spk.service.ProsesSnapshotService;
import com.spk.service.SawService;
import com.spk.repository.HasilPerhitunganRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/proses")
public class ProsesPerhitunganController {

    private final NormalisasiService normalisasiService;
    private final SawService sawService;
    private final ProsesSnapshotService snapshotService;
    private final HasilPerhitunganRepository hasilRepo;

    public ProsesPerhitunganController(
            NormalisasiService normalisasiService,
            SawService sawService,
            ProsesSnapshotService snapshotService,
            HasilPerhitunganRepository hasilRepo
    ) {
        this.normalisasiService = normalisasiService;
        this.sawService = sawService;
        this.snapshotService = snapshotService;
        this.hasilRepo = hasilRepo;
    }

    @PostMapping("/normalisasi")
    public Map<String, Object> hitungNormalisasi() {

        snapshotService.simpanSnapshotProses();

        var result = normalisasiService.hitungNormalisasi();

        return Map.of(
                "normalisasi", result.normalisasi(),
                "skipped", result.skipped()
        );
    }

    @PostMapping("/hitung-saw")
    public Map<String, Object> hitungSaw() {

        snapshotService.simpanSnapshotProses();

        var result = normalisasiService.hitungNormalisasi();
        List<HasilPerhitungan> hasilSaw = sawService.hitungSaw(result.normalisasi());

        return Map.of(
                "normalisasi", result.normalisasi(),
                "hasil", hasilSaw,
                "skipped", result.skipped()
        );
    }

    @PostMapping("/simpan-hasil")
    public Map<String, Object> simpanHasil(@RequestBody List<HasilPerhitungan> hasil) {
        hasilRepo.deleteAll();
        hasilRepo.saveAll(hasil);
        return Map.of("status", "Hasil berhasil disimpan");
    }
}
