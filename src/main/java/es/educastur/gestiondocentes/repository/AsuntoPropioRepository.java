package es.educastur.gestiondocentes.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import es.educastur.gestiondocentes.model.AsuntoPropio;
import es.educastur.gestiondocentes.model.Docente;

public interface AsuntoPropioRepository extends JpaRepository<AsuntoPropio, Integer> {

    // UC6: consultar asuntos propios por docente
    List<AsuntoPropio> findByDocente_Id(Integer docenteId);

    // Asuntos aprobados y con fecha >= hoy
    List<AsuntoPropio> findByDocente_IdAndAprobadoTrueAndFechaSolicitadaGreaterThanEqual(
            Integer docenteId, LocalDate hoy);

    // Docente que más asuntos disfrutó (aprobados y fecha < hoy)
    @Query("select a.docente from AsuntoPropio a where a.aprobado = true and a.fechaSolicitada < :hoy group by a.docente order by count(a) desc")
    List<Docente> topDocenteMasDisfrutados(LocalDate hoy, Pageable pageable);
}
