package es.educastur.gestiondocentes.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import es.educastur.gestiondocentes.model.Guardia;

public interface GuardiaRepository extends JpaRepository<Guardia, Integer> {
    List<Guardia> findByFecha(LocalDate fecha);
}
