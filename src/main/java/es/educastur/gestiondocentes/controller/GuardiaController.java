package es.educastur.gestiondocentes.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import es.educastur.gestiondocentes.model.Docente;
import es.educastur.gestiondocentes.model.Guardia;
import es.educastur.gestiondocentes.repository.DocenteRepository;
import es.educastur.gestiondocentes.repository.GuardiaRepository;

@RestController
@RequestMapping("/guardias")
public class GuardiaController {

    private final GuardiaRepository guardiaRepo;
    private final DocenteRepository docenteRepo;

    public GuardiaController(GuardiaRepository guardiaRepo, DocenteRepository docenteRepo) {
        this.guardiaRepo = guardiaRepo;
        this.docenteRepo = docenteRepo;
    }

    // GET /guardias
    @GetMapping
    public List<Guardia> listar() {
        return guardiaRepo.findAll();
    }

    // GET /guardias/por-fecha?fecha=2025-12-20
    @GetMapping("/por-fecha")
    public List<Guardia> porFecha(@RequestParam String fecha) {
        return guardiaRepo.findByFecha(LocalDate.parse(fecha));
    }

    // POST /guardias/asignar?docenteId=1&fecha=2025-12-20&tramo=1ªHora
    @PostMapping("/asignar")
    public Guardia asignar(@RequestParam Integer docenteId,
                           @RequestParam String fecha,
                           @RequestParam String tramo) {

        Docente docente = docenteRepo.findById(docenteId).orElseThrow();

        Guardia g = new Guardia();
        g.setDocente(docente);
        g.setFecha(LocalDate.parse(fecha));
        g.setTramoHorario(tramo);
        g.setRealizada(false);

        return guardiaRepo.save(g);
    }

    // PUT /guardias/{id}/realizada
    @PutMapping("/{id}/realizada")
    public Guardia marcarRealizada(@PathVariable Integer id) {
        Guardia g = guardiaRepo.findById(id).orElseThrow();
        g.setRealizada(true);
        return guardiaRepo.save(g);
    }
}
