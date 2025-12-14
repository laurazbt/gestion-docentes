package es.educastur.gestiondocentes.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import es.educastur.gestiondocentes.model.AsuntoPropio;
import es.educastur.gestiondocentes.model.Docente;
import es.educastur.gestiondocentes.repository.AsuntoPropioRepository;
import es.educastur.gestiondocentes.repository.DocenteRepository;

@RestController
@RequestMapping("/asuntos-propios")
public class AsuntoPropioController {

    private final AsuntoPropioRepository asuntoRepo;
    private final DocenteRepository docenteRepo;

    public AsuntoPropioController(AsuntoPropioRepository asuntoRepo, DocenteRepository docenteRepo) {
        this.asuntoRepo = asuntoRepo;
        this.docenteRepo = docenteRepo;
    }

    // UC2: solicitar asunto propio
    @PostMapping("/solicitar")
    public AsuntoPropio solicitar(@RequestParam Integer docenteId, @RequestParam String fecha) {
        Docente d = docenteRepo.findById(docenteId).orElseThrow();

        AsuntoPropio a = new AsuntoPropio();
        a.setDocente(d);
        a.setFechaSolicitada(LocalDate.parse(fecha)); // YYYY-MM-DD
        a.setAprobado(null);
        a.setFechaTramitacion(null);

        return asuntoRepo.save(a);
    }

    // UC5: validar o denegar
    @PutMapping("/{id}/validar")
    public AsuntoPropio validar(@PathVariable Integer id, @RequestParam boolean aprobado) {
        AsuntoPropio a = asuntoRepo.findById(id).orElseThrow();
        a.setAprobado(aprobado);
        a.setFechaTramitacion(LocalDate.now());
        return asuntoRepo.save(a);
    }

    // UC6: consultar por docente
    @GetMapping("/consultar")
    public List<AsuntoPropio> consultar(@RequestParam Integer docenteId) {
        return asuntoRepo.findByDocente_Id(docenteId);
    }

    // Asuntos pendientes aprobados (fecha >= hoy)
    @GetMapping("/pendientes")
    public List<AsuntoPropio> pendientes(@RequestParam Integer docenteId) {
        return asuntoRepo.findByDocente_IdAndAprobadoTrueAndFechaSolicitadaGreaterThanEqual(
                docenteId, LocalDate.now());
    }

    // Docente con más asuntos disfrutados
    @GetMapping("/top-disfrutados")
    public Docente topDisfrutados() {
        List<Docente> lista = asuntoRepo.topDocenteMasDisfrutados(
                LocalDate.now(), PageRequest.of(0, 1));
        return lista.isEmpty() ? null : lista.get(0);
    }
}
