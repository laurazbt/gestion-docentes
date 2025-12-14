package es.educastur.gestiondocentes.model;

import java.time.LocalDate;
import jakarta.persistence.*;

@Entity
@Table(name = "asunto_propio")
public class AsuntoPropio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "fecha_solicitada", nullable = false)
    private LocalDate fechaSolicitada;

    @Column(name = "fecha_tramitacion")
    private LocalDate fechaTramitacion;

    // null = pendiente | true = aprobado | false = denegado
    private Boolean aprobado;

    @ManyToOne(optional = false)
    @JoinColumn(name = "docente_id")
    private Docente docente;

    public AsuntoPropio() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public LocalDate getFechaSolicitada() { return fechaSolicitada; }
    public void setFechaSolicitada(LocalDate fechaSolicitada) { this.fechaSolicitada = fechaSolicitada; }

    public LocalDate getFechaTramitacion() { return fechaTramitacion; }
    public void setFechaTramitacion(LocalDate fechaTramitacion) { this.fechaTramitacion = fechaTramitacion; }

    public Boolean getAprobado() { return aprobado; }
    public void setAprobado(Boolean aprobado) { this.aprobado = aprobado; }

    public Docente getDocente() { return docente; }
    public void setDocente(Docente docente) { this.docente = docente; }
}
