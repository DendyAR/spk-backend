package com.spk.controller;

import com.spk.model.Kriteria;
import com.spk.service.KriteriaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/kriteria")

public class KriteriaController {

    private final KriteriaService service;

    public KriteriaController(KriteriaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Kriteria> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Kriteria getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Kriteria save(@RequestBody Kriteria k) {
        return service.save(k);
    }

    @PutMapping("/{id}")
    public Kriteria update(@PathVariable Long id, @RequestBody Kriteria k) {
        return service.update(id, k);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
