package com.spk.controller;

import com.spk.model.HasilPerhitungan;
import com.spk.service.HasilPerhitunganService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hasil")

public class HasilPerhitunganController {

    private final HasilPerhitunganService service;

    public HasilPerhitunganController(HasilPerhitunganService service) {
        this.service = service;
    }

    @GetMapping
    public List<HasilPerhitungan> getAll() {
        return service.findAll();
    }

    @PostMapping
    public HasilPerhitungan save(@RequestBody HasilPerhitungan h) {
        return service.save(h);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
