package com.universite.gestion.controller;

import com.universite.gestion.model.Etudiant;
import com.universite.gestion.repository.EtudiantRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
public class EtudiantController {
    private final EtudiantRepository repository;

    public EtudiantController(EtudiantRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Etudiant> lister() { return repository.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Etudiant> chercher(@PathVariable @NonNull Long id) {
        return repository.findById(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Etudiant> creer(@Valid @RequestBody @NonNull Etudiant etudiant) {
        Etudiant cree = repository.save(etudiant);
        return ResponseEntity.status(HttpStatus.CREATED).body(cree);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Etudiant> modifier(@PathVariable @NonNull Long id, @RequestBody @NonNull Etudiant donnees) {
        return repository.findById(id).map(etudiant -> {
            etudiant.setNom(donnees.getNom());
            etudiant.setEmail(donnees.getEmail());
            return ResponseEntity.ok(repository.save(etudiant));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable @NonNull Long id) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
