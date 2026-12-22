import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session session = sf.openSession();

        // La tabla se crea antes de la transacción de inserción.
        Transaction tx = session.beginTransaction();
        try {
            session.createNativeQuery("CREATE TABLE IF NOT EXISTS retenciones (" +
                    "Nombre_Empleado VARCHAR(25), Nombre_Departamento VARCHAR(15), " +
                    "Salario_Bruto DECIMAL(10,2), Retencion DECIMAL(10,2), " +
                    "Salario_Neto DECIMAL(10,2))").executeUpdate();
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            System.out.println("Error al crear la tabla: " + e.getMessage());
            session.close();
            sf.close();
            return;
        }

        tx = session.beginTransaction();
        try {
            // Evita duplicar la tabla de resultados en una segunda ejecución.
            session.createNativeQuery("DELETE FROM retenciones").executeUpdate();
            Query<Empleado> query = session.createQuery(
                    "FROM Empleado ORDER BY empNo", Empleado.class);
            List<Empleado> empleados = query.getResultList();

            for (Empleado empleado : empleados) {
                double bruto = empleado.getSalario();
                double retencion;
                if (bruto < 1500) {
                    retencion = bruto * 0.10;
                } else if (bruto < 2500) {
                    retencion = bruto * 0.15;
                } else {
                    retencion = bruto * 0.20;
                }
                double neto = bruto - retencion;
                Query<?> insertar = session.createNativeQuery(
                        "INSERT INTO retenciones VALUES (:emp, :dep, :bruto, :ret, :neto)");
                insertar.setParameter("emp", empleado.getNombre());
                insertar.setParameter("dep", empleado.getDepartamento().getNombre());
                insertar.setParameter("bruto", bruto);
                insertar.setParameter("ret", retencion);
                insertar.setParameter("neto", neto);
                insertar.executeUpdate();
            }

            // De mayor a menor, para no modificar dos veces una fila.
            session.createNativeQuery("UPDATE retenciones SET Salario_Neto = 3300 " +
                    "WHERE Salario_Neto >= 2200 AND Salario_Neto < 3200").executeUpdate();
            session.createNativeQuery("UPDATE retenciones SET Salario_Neto = 2300 " +
                    "WHERE Salario_Neto >= 750 AND Salario_Neto < 2200").executeUpdate();
            session.createNativeQuery("UPDATE retenciones SET Salario_Neto = 1000 " +
                    "WHERE Salario_Neto < 750").executeUpdate();
            tx.commit();
            System.out.println("Registros calculados: " + empleados.size());
        } catch (Exception e) {
            tx.rollback();
            System.out.println("No se pudieron guardar las retenciones: " + e.getMessage());
            session.close();
            sf.close();
            return;
        }

        Query<Object[]> query = session.createNativeQuery(
                "SELECT * FROM retenciones ORDER BY Nombre_Empleado", Object[].class);
        List<Object[]> resultados = query.getResultList();
        System.out.println("EMPLEADO | DEPARTAMENTO | BRUTO | RETENCION | NETO");
        for (Object[] fila : resultados) {
            System.out.println(fila[0] + " | " + fila[1] + " | " + fila[2] +
                    " | " + fila[3] + " | " + fila[4]);
        }
        session.close();
        sf.close();
    }
}
