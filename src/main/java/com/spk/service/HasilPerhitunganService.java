package com.spk.service;

import com.spk.model.HasilPerhitungan;
import java.util.List;

public interface HasilPerhitunganService {

    List<HasilPerhitungan> findAll();
    HasilPerhitungan save(HasilPerhitungan h);
    void delete(Long id);
}
