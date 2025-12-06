package com.spk.controller;

import com.spk.model.ProsesPerhitungan;
import com.spk.service.ProsesPerhitunganCrudService;
import com.spk.service.ProsesPerhitunganService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/proses")
public class ProsesPerhitunganController {

    private final ProsesPerhitunganCrudService crudService;
    private final ProsesPerhitunganService prosesService;

    public ProsesPerhitunganController(
        ProsesPerhitunganCrudService crudService,
        ProsesPerhitunganService prosesService
    ) {
        this.crudService = crudService;
        this.prosesService = prosesService;
    }

    @GetMapping
    public List<ProsesPerhitungan> getAll() {
        return crudService.findAll();
    }

    @GetMapping("/{id}")
    public ProsesPerhitungan getById(@PathVariable Long id) {
        return crudService.findById(id);
    }

    @PostMapping
    public ProsesPerhitungan save(@RequestBody ProsesPerhitungan p) {
        return crudService.save(p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        crudService.delete(id);
    }

    @PostMapping("/hitung-saw")
    public Map<String, Object> hitungSaw() {
        return prosesService.hitungSaw();
    }
}
