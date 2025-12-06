package com.spk.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.spk.model.Penilaian;

public interface PenilaianRepository extends JpaRepository<Penilaian, Long> {
    List<Penilaian> findByPerawatId(Long perawatId);
    List<Penilaian> findByKriteriaId(Long kriteriaId);
}

