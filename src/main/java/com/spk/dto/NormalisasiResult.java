package com.spk.dto;

import java.util.List;
import java.util.Map;

public record NormalisasiResult(
        Map<Long, Map<Long, Double>> normalisasi,
        List<String> skipped
) {}
