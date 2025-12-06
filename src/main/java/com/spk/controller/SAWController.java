package com.spk.controller;

import com.spk.model.HasilPerhitungan;
import com.spk.service.SAWService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/saw")

@RequiredArgsConstructor
public class SAWController {

    private final SAWService sawService;

    /**
     * Jalankan perhitungan SAW lengkap dan simpan hasil.
     * Mengembalikan list hasil (ordered by ranking).
     */
    @PostMapping("/run")
    public ResponseEntity<List<HasilPerhitungan>> runSAW() {
        List<HasilPerhitungan> results = sawService.runPerhitungan();
        return ResponseEntity.ok(results);
    }
}
