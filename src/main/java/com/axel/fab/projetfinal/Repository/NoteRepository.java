package com.axel.fab.projetfinal.Repository;


import com.axel.fab.projetfinal.Model.Note;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoteRepository extends JpaRepository<Note, Long> {
}
