package com.spk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spk.model.HasilPerhitungan;
import com.spk.model.ProsesPerhitungan;

public interface ProsesPerhitunganRepository extends JpaRepository<ProsesPerhitungan, Long> {

    void save(List<HasilPerhitungan> hasil);
}
