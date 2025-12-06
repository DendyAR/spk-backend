package com.spk.service;

import com.spk.model.HasilPerhitungan;
import java.util.List;

public interface SAWService {
    /**
     * Jalankan proses SAW: normalisasi, bobot, penentuan ranking, simpan ke tabel hasil_perhitungan.
     * Mengembalikan list hasil yang disimpan.
     */
    List<HasilPerhitungan> runPerhitungan();
}
