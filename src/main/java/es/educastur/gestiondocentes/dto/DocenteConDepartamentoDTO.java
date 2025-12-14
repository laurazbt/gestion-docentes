package es.educastur.gestiondocentes.dto;

public class DocenteConDepartamentoDTO {

    private Integer id;
    private String nombre;
    private String apellidos;
    private String email;
    private String siglas;

    private Integer departamentoId;
    private String departamentoNombre;
    private String departamentoCodigo;

    public DocenteConDepartamentoDTO() {}

    public DocenteConDepartamentoDTO(Integer id, String nombre, String apellidos, String email, String siglas,
                                     Integer departamentoId, String departamentoNombre, String departamentoCodigo) {
        this.id = id;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
        this.siglas = siglas;
        this.departamentoId = departamentoId;
        this.departamentoNombre = departamentoNombre;
        this.departamentoCodigo = departamentoCodigo;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSiglas() { return siglas; }
    public void setSiglas(String siglas) { this.siglas = siglas; }

    public Integer getDepartamentoId() { return departamentoId; }
    public void setDepartamentoId(Integer departamentoId) { this.departamentoId = departamentoId; }

    public String getDepartamentoNombre() { return departamentoNombre; }
    public void setDepartamentoNombre(String departamentoNombre) { this.departamentoNombre = departamentoNombre; }

    public String getDepartamentoCodigo() { return departamentoCodigo; }
    public void setDepartamentoCodigo(String departamentoCodigo) { this.departamentoCodigo = departamentoCodigo; }
}
