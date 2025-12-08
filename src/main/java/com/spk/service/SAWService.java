package com.spk.service;

import com.spk.model.HasilPerhitungan;

import java.util.List;
import java.util.Map;

public interface SawService {
    List<HasilPerhitungan> hitungSaw(Map<Long, Map<Long, Double>> normalisasi);
}
