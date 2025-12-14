package es.educastur.gestiondocentes.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;

import es.educastur.gestiondocentes.model.Docente;
import es.educastur.gestiondocentes.repository.DocenteRepository;
import es.educastur.gestiondocentes.dto.DocenteDTO;
import es.educastur.gestiondocentes.dto.DocenteConDepartamentoDTO;

@RestController
@RequestMapping("/docentes")
public class DocenteController {

    private final DocenteRepository docenteRepository;

    public DocenteController(DocenteRepository docenteRepository) {
        this.docenteRepository = docenteRepository;
    }

    // GET /docentes
    @GetMapping
    public List<Docente> listar() {
        return docenteRepository.findAll();
    }

    // GET /docentes/ordenados-apellidos
    @GetMapping("/ordenados-apellidos")
    public List<Docente> ordenadosPorApellidos() {
        return docenteRepository.findAllByOrderByApellidosAsc();
    }
    
    // GET /docentes/por-departamento/{nombre}
    @GetMapping("/por-departamento/{nombre}")
    public List<Docente> docentesPorDepartamento(@PathVariable String nombre) {
        return docenteRepository.findByDepartamento_Nombre(nombre);
    }
    // GET /docentes/count-por-departamento/{codigo}
    @GetMapping("/count-por-departamento/{codigo}")
    public long contarPorCodigoDepartamento(@PathVariable String codigo) {
        return docenteRepository.countByDepartamento_Codigo(codigo);
    }
    // GET /docentes/dto
    @GetMapping("/dto")
    public List<DocenteDTO> listarDTO() {
        return docenteRepository.findAll().stream()
                .map(d -> new DocenteDTO(d.getId(), d.getNombre(), d.getApellidos(), d.getEmail(), d.getSiglas()))
                .collect(Collectors.toList());
    }

    // GET /docentes/dto-con-departamento
    @GetMapping("/dto-con-departamento")
    public List<DocenteConDepartamentoDTO> listarDTOConDepartamento() {
        return docenteRepository.findAll().stream()
                .map(d -> new DocenteConDepartamentoDTO(
                        d.getId(), d.getNombre(), d.getApellidos(), d.getEmail(), d.getSiglas(),
                        d.getDepartamento().getId(),
                        d.getDepartamento().getNombre(),
                        d.getDepartamento().getCodigo()
                ))
                .collect(Collectors.toList());
    }



}
