import jakarta.persistence.*;

@Entity
@Table(name = "empleado")

public class Empleado {
    @Id
    @Column(name = "emp_no")
    private String empNo;
    private String nombre;
    private Integer salario;
    @ManyToOne
    @JoinColumn(name = "dept_no")
    private Departamento departamento;

    public Empleado() {
    }

    public Empleado(String empNo, String nombre, Integer salario, Departamento departamento) {
        this.empNo = empNo;
        this.nombre = nombre;
        this.salario = salario;
        this.departamento = departamento;
    }

    public String getEmpNo() {
        return empNo;
    }

    public void setEmpNo(String empNo) {
        this.empNo = empNo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getSalario() {
        return salario;
    }

    public void setSalario(Integer salario) {
        this.salario = salario;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }

    @Override
    public String toString() {
        return empNo + " | " + nombre + " | " + salario + " | " + departamento;
    }
}
