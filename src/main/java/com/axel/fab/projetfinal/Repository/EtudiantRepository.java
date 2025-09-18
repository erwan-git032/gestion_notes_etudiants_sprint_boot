package com.axel.fab.projetfinal.Repository;


import com.axel.fab.projetfinal.Model.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
}