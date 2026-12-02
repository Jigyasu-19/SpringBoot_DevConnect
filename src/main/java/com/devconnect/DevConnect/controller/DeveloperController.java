package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/developers")
public class DeveloperController {

    private final DeveloperService developerService;

    DeveloperController(DeveloperService developerService) {
        this.developerService = developerService;
    }

    @GetMapping
    public List<Developer> getAllDevelopers() {
        return developerService.getAllDevelopers();
    }

    // Path Variable
    @GetMapping("/{id}")
    public Developer getDeveloperByID(@PathVariable Long id) {
        Developer developer = developerService.getDeveloperById(id);
        if (developer == null) {
            throw new org.springframework.web.server.ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Developer not found"
            );
        }
        return developer;
    }

    @GetMapping("/search")
    public List<Developer> getDevelopersBySkill(
            @RequestParam String skill,
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "0") int cpunt
    ) {

        return ResponseEntity.ok().body(developerService.getDeveloperBySkill(skill)).getBody();
    }

    @PostMapping

    public ResponseEntity<Developer> createDeveloper(@RequestBody Developer developer) {
        for (Developer existingDeveloper : developerService.getAllDevelopers()) {
            if (existingDeveloper.getPhoneNumber() != null
                    && existingDeveloper.getPhoneNumber().equals(developer.getPhoneNumber())
                    || existingDeveloper.getEmail() != null
                    && existingDeveloper.getEmail().equals(developer.getEmail())) {
                return ResponseEntity.status(HttpStatus.CONFLICT).body(developer);
            }
        }

        Developer created = developerService.createDeveloper(developer);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Developer> replaceDeveloper(@PathVariable Long id, @RequestBody Developer developer) {
        Developer replaced = developerService.replaceDeveloper(id, developer);
        if (replaced == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new Developer());
        }
        return ResponseEntity.ok(replaced);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Developer> updateDeveloper(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates) {
        Developer updated = developerService.updateDeveloper(id, updates);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

}
