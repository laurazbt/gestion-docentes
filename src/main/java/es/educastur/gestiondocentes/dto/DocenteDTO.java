package es.educastur.gestiondocentes.dto;

public class DocenteDTO {

    private Integer id;
    private String nombre;
    private String apellidos;
    private String email;
    private String siglas;

    public DocenteDTO() {}

    public DocenteDTO(Integer id, String nombre, String apellidos, String email, String siglas) {
        this.id = id;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
        this.siglas = siglas;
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
}
