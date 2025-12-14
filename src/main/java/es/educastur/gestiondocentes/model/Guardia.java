package es.educastur.gestiondocentes.model;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;

@Entity
@Table(name = "guardia")
public class Guardia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(name = "tramo_horario", nullable = false, length = 50)
    private String tramoHorario;

    @Column(nullable = false)
    private boolean realizada = false;

    @JsonIgnoreProperties({"docentes"}) // evita líos si el Docente trae relaciones
    @ManyToOne(optional = false)
    @JoinColumn(name = "docente_id", nullable = false)
    private Docente docente;

    public Guardia() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public String getTramoHorario() { return tramoHorario; }
    public void setTramoHorario(String tramoHorario) { this.tramoHorario = tramoHorario; }

    public boolean isRealizada() { return realizada; }
    public void setRealizada(boolean realizada) { this.realizada = realizada; }

    public Docente getDocente() { return docente; }
    public void setDocente(Docente docente) { this.docente = docente; }
}
