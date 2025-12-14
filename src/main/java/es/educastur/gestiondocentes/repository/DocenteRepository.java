package es.educastur.gestiondocentes.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import es.educastur.gestiondocentes.model.Docente;

public interface DocenteRepository extends JpaRepository<Docente, Integer> {
    List<Docente> findAllByOrderByApellidosAsc();
    List<Docente> findByDepartamento_Nombre(String nombre);
    long countByDepartamento_Codigo(String codigo);
}
