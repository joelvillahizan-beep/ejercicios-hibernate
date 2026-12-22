import jakarta.persistence.*;
import java.sql.Date;
import java.util.List;
@Entity
@Table(name = "seguro")

public class Seguro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idSeguro;
    private String nif;
    private String nombre;
    private String apellido1;
    private String apellido2;
    private String sexo;
    private Integer edad;
    private Integer numHijos;
    private Date fechaCreacion;
    @OneToMany(mappedBy = "seguro")
    private List<AsistenciaMedica> asistencias;

    public Seguro() {
    }

    public Seguro(String nif, String nombre, String apellido1, String apellido2, String sexo, Integer edad, Integer numHijos, Date fechaCreacion) {
        this.nif = nif;
        this.nombre = nombre;
        this.apellido1 = apellido1;
        this.apellido2 = apellido2;
        this.sexo = sexo;
        this.edad = edad;
        this.numHijos = numHijos;
        this.fechaCreacion = fechaCreacion;
    }

    public Integer getIdSeguro() {
        return idSeguro;
    }

    public void setIdSeguro(Integer idSeguro) {
        this.idSeguro = idSeguro;
    }

    public String getNif() {
        return nif;
    }

    public void setNif(String nif) {
        this.nif = nif;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido1() {
        return apellido1;
    }

    public void setApellido1(String apellido1) {
        this.apellido1 = apellido1;
    }

    public String getApellido2() {
        return apellido2;
    }

    public void setApellido2(String apellido2) {
        this.apellido2 = apellido2;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public Integer getNumHijos() {
        return numHijos;
    }

    public void setNumHijos(Integer numHijos) {
        this.numHijos = numHijos;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public List<AsistenciaMedica> getAsistencias() {
        return asistencias;
    }

    public void setAsistencias(List<AsistenciaMedica> asistencias) {
        this.asistencias = asistencias;
    }

    @Override
    public String toString() {
        return idSeguro + " | " + nif + " | " + nombre + " " + apellido1 + " " + apellido2 + " | " + sexo + " | Edad: " + edad + " | Hijos: " + numHijos + " | " + fechaCreacion;
    }
}
