package com.axel.fab.projetfinal.Controller;


import com.axel.fab.projetfinal.Model.Etudiant;
import com.axel.fab.projetfinal.Repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/etudiants")
public class EtudiantController {

    @Autowired
    private EtudiantRepository repo;

    @GetMapping
    public List<Etudiant> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Etudiant> getById(@PathVariable Long id) {
        return repo.findById(id);
    }

    @PostMapping
    public Etudiant create(@RequestBody Etudiant etudiant) {
        return repo.save(etudiant);
    }

    @PutMapping("/{id}")
    public Etudiant update(@PathVariable Long id, @RequestBody Etudiant e) {
        e.setId(id);
        return repo.save(e);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
