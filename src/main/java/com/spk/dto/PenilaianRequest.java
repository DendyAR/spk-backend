package com.spk.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class PenilaianRequest {
    private Long perawatId;
    private Long kriteriaId;
    private Double nilai;
}

