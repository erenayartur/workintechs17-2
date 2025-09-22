package com.workintech.s17d2.rest;
import com.workintech.s17d2.model.Developer;
import com.workintech.s17d2.tax.DeveloperTax;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
@RestController
@RequestMapping("/developers")
public class DeveloperController {

    private final DeveloperTax developerTax;



    public Map<Integer, Developer> developers;

    public DeveloperController(DeveloperTax developerTax) {
        this.developerTax = developerTax;
    }

    @PostConstruct
    public void init() {
        this.developers = new ConcurrentHashMap<>();
    }

    @PostMapping
    public ResponseEntity<Developer> create(@RequestBody Developer dev) {
        if (dev == null || dev.getId() == null) {
            return ResponseEntity.badRequest().build();
        }
        developers.put(dev.getId(), dev);
        return ResponseEntity.status(HttpStatus.CREATED).body(dev);
    }

    @GetMapping
    public ResponseEntity<List<Developer>> getAll() {
        return ResponseEntity.ok(new ArrayList<>(developers.values()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Developer> getById(@PathVariable Integer id) {
        Developer dev = developers.get(id);
        return (dev != null) ? ResponseEntity.ok(dev) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Developer> update(@PathVariable Integer id, @RequestBody Developer dev) {
        if (!developers.containsKey(id)) {
            return ResponseEntity.notFound().build();
        }
        dev.setId(id);
        developers.put(id, dev);
        return ResponseEntity.ok(dev);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!developers.containsKey(id)) {
            return ResponseEntity.notFound().build();
        }
        developers.remove(id);
        return ResponseEntity.ok().build();
    }
    }