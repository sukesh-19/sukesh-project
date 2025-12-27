package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Module;

@RestController
@RequestMapping("/modules")
public class ModuleController {

    private List<Module> moduleList = new ArrayList<>();

    @PostMapping
    public ResponseEntity<Module> createModule(@RequestBody(required = false) Module module) {
        if (module == null) return ResponseEntity.status(400).build();
        moduleList.add(module);
        return ResponseEntity.status(201).body(module);
    }

    @GetMapping
    public ResponseEntity<List<Module>> getAllModules() {
        if (moduleList.size() == 0) return ResponseEntity.status(204).build();
        return ResponseEntity.status(200).body(moduleList);
    }

    @PutMapping
    public ResponseEntity<Module> updateModule(@RequestBody Module module) {
        return ResponseEntity.status(200).body(module);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteModule() {
        return ResponseEntity.status(204).build();
    }
}
