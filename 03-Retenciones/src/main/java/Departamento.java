import jakarta.persistence.*;

@Entity
@Table(name = "departamento")

public class Departamento {
    @Id
    @Column(name = "dept_no")
    private Integer deptNo;
    private String nombre;
    private String ubicacion;

    public Departamento() {
    }

    public Departamento(Integer deptNo, String nombre, String ubicacion) {
        this.deptNo = deptNo;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
    }

    public Integer getDeptNo() {
        return deptNo;
    }

    public void setDeptNo(Integer deptNo) {
        this.deptNo = deptNo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    @Override
    public String toString() {
        return deptNo + " | " + nombre + " | " + ubicacion;
    }
}
