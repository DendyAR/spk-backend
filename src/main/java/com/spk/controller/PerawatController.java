package com.spk.controller;

import com.spk.model.Perawat;
import com.spk.service.PerawatService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/perawat")

public class PerawatController {

    private final PerawatService service;

    public PerawatController(PerawatService service) {
        this.service = service;
    }

    @GetMapping
    public List<Perawat> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Perawat getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Perawat save(@RequestBody Perawat p) {
        return service.save(p);
    }

    @PutMapping("/{id}")
    public Perawat update(@PathVariable Long id, @RequestBody Perawat p) {
        return service.update(id, p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
