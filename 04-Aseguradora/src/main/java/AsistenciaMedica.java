import jakarta.persistence.*;
import java.sql.Date;
@Entity
@Table(name = "asistencia_medica")
@NamedQuery(name = "grandesGastos",
        query = "FROM AsistenciaMedica WHERE coste >= 10000")
public class AsistenciaMedica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idAsistencia")
    private Integer idAsistenciaMedica;
    private Date fecha;
    private String descripcion;
    private Double coste;
    @ManyToOne
    @JoinColumn(name = "idSeguro")
    private Seguro seguro;

    public AsistenciaMedica() {
    }

    public AsistenciaMedica(Date fecha, String descripcion, Double coste, Seguro seguro) {
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.coste = coste;
        this.seguro = seguro;
    }

    public Integer getIdAsistenciaMedica() {
        return idAsistenciaMedica;
    }

    public void setIdAsistenciaMedica(Integer idAsistenciaMedica) {
        this.idAsistenciaMedica = idAsistenciaMedica;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getCoste() {
        return coste;
    }

    public void setCoste(Double coste) {
        this.coste = coste;
    }

    public Seguro getSeguro() {
        return seguro;
    }

    public void setSeguro(Seguro seguro) {
        this.seguro = seguro;
    }

    @Override
    public String toString() {
        return idAsistenciaMedica + " | " + fecha + " | " + descripcion + " | " + coste + " € | Seguro: " + seguro.getIdSeguro();
    }
}
