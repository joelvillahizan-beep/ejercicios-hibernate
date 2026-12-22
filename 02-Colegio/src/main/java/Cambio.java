import jakarta.persistence.*;

@Entity
@Table(name = "Cambios")

public class Cambio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Integer id;
    @Column(name = "Tipo")
    private String tipo;
    @Column(name = "Matricula")
    private Integer matricula;
    @Column(name = "Incremento")
    private Integer incremento;

    public Cambio() {
    }

    public Cambio(String tipo, Integer matricula, Integer incremento) {
        this.tipo = tipo;
        this.matricula = matricula;
        this.incremento = incremento;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Integer getMatricula() {
        return matricula;
    }

    public void setMatricula(Integer matricula) {
        this.matricula = matricula;
    }

    public Integer getIncremento() {
        return incremento;
    }

    public void setIncremento(Integer incremento) {
        this.incremento = incremento;
    }

    @Override
    public String toString() {
        return id + " | " + tipo + " | Matrícula: " + matricula + " | Incremento: " + incremento;
    }
}
