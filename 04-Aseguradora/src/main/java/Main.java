import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SessionFactory sf = HibernateUtil.getSessionFactory();
        int opcion;
        do {
            System.out.println("\n1. Alta de asistencia médica");
            System.out.println("2. Asistencias de un seguro");
            System.out.println("3. Incrementar coste un 5%");
            System.out.println("4. Baja de asistencia");
            System.out.println("5. Consultas");
            System.out.println("6. Salir");
            System.out.print("Opción: ");
            opcion = Integer.parseInt(sc.nextLine());
            switch (opcion) {
                case 1: alta(sf, sc); break;
                case 2: listado(sf, sc); break;
                case 3: actualizar(sf, sc); break;
                case 4: baja(sf, sc); break;
                case 5: consultas(sf); break;
                case 6: System.out.println("Fin del programa."); break;
                default: System.out.println("Opción incorrecta.");
            }
        } while (opcion != 6);
        sf.close();
        sc.close();
    }

    public static void alta(SessionFactory sf, Scanner sc) {
        System.out.print("Identificador del seguro: ");
        int id = Integer.parseInt(sc.nextLine());
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();
        try {
            Seguro seguro = session.get(Seguro.class, id);
            if (seguro == null) {
                tx.rollback();
                System.out.println("El seguro no existe.");
            } else {
                System.out.print("Fecha (AAAA-MM-DD): ");
                Date fecha = Date.valueOf(sc.nextLine());
                System.out.print("Descripción: ");
                String descripcion = sc.nextLine();
                System.out.print("Coste: ");
                double coste = Double.parseDouble(sc.nextLine());
                AsistenciaMedica asistencia = new AsistenciaMedica(fecha, descripcion, coste, seguro);
                session.persist(asistencia);
                tx.commit();
                System.out.println("Asistencia creada: " + asistencia);
            }
        } catch (Exception e) {
            tx.rollback();
            System.out.println("Error: " + e.getMessage());
        }
        session.close();
    }

    public static void listado(SessionFactory sf, Scanner sc) {
        System.out.print("Identificador del seguro: ");
        int id = Integer.parseInt(sc.nextLine());
        Session session = sf.openSession();
        Seguro seguro = session.get(Seguro.class, id);
        if (seguro == null) {
            System.out.println("El seguro no existe.");
        } else {
            List<AsistenciaMedica> asistencias = seguro.getAsistencias();
            if (asistencias.isEmpty()) {
                System.out.println("No tiene asistencias médicas.");
            }
            for (AsistenciaMedica asistencia : asistencias) {
                System.out.println(asistencia);
            }
        }
        session.close();
    }

    public static void actualizar(SessionFactory sf, Scanner sc) {
        System.out.print("Identificador de asistencia: ");
        int id = Integer.parseInt(sc.nextLine());
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();
        try {
            AsistenciaMedica asistencia = session.get(AsistenciaMedica.class, id);
            if (asistencia != null) {
                asistencia.setCoste(asistencia.getCoste() * 1.05);
                session.merge(asistencia);
                tx.commit();
                System.out.println("Coste actualizado: " + asistencia.getCoste());
            } else {
                tx.rollback();
                System.out.println("La asistencia no existe.");
            }
        } catch (Exception e) {
            tx.rollback();
            System.out.println("Error: " + e.getMessage());
        }
        session.close();
    }

    public static void baja(SessionFactory sf, Scanner sc) {
        System.out.print("Identificador de asistencia: ");
        int id = Integer.parseInt(sc.nextLine());
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();
        try {
            AsistenciaMedica asistencia = session.get(AsistenciaMedica.class, id);
            if (asistencia != null) {
                session.remove(asistencia);
                tx.commit();
                System.out.println("Asistencia " + id + " eliminada.");
            } else {
                tx.rollback();
                System.out.println("La asistencia no existe.");
            }
        } catch (Exception e) {
            tx.rollback();
            System.out.println("Error: " + e.getMessage());
        }
        session.close();
    }

    public static void consultas(SessionFactory sf) {
        Session session = sf.openSession();

        System.out.println("\n1. Todos los seguros");
        Query<Seguro> q1 = session.createQuery("FROM Seguro", Seguro.class);
        for (Seguro seguro : q1.getResultList()) {
            System.out.println(seguro);
        }

        System.out.println("\n2. NIF y nombre");
        Query<Object[]> q2 = session.createQuery(
                "SELECT nif, nombre FROM Seguro", Object[].class);
        for (Object[] fila : q2.getResultList()) {
            System.out.println(fila[0] + " | " + fila[1]);
        }

        System.out.println("\n3. Solo NIF");
        Query<String> q3 = session.createQuery("SELECT nif FROM Seguro", String.class);
        for (String nif : q3.getResultList()) {
            System.out.println(nif);
        }

        System.out.println("\n4. NIF de Marcos Tortosa Oltra");
        Query<String> q4 = session.createQuery(
                "SELECT nif FROM Seguro WHERE nombre = :nombre " +
                "AND apellido1 = :apellido1 AND apellido2 = :apellido2", String.class);
        q4.setParameter("nombre", "Marcos");
        q4.setParameter("apellido1", "Tortosa");
        q4.setParameter("apellido2", "Oltra");
        System.out.println(q4.uniqueResult());

        // 5. NamedQuery grandesGastos definida en AsistenciaMedica.java
        System.out.println("\n6. Identificadores de grandesGastos");
        Query<AsistenciaMedica> q6 = session.createNamedQuery(
                "grandesGastos", AsistenciaMedica.class);
        for (AsistenciaMedica asistencia : q6.getResultList()) {
            System.out.println(asistencia.getIdAsistenciaMedica());
        }

        System.out.println("\n7. Asistencias entre 2000 y 5000 euros");
        Query<Integer> q7 = session.createQuery(
                "SELECT idAsistenciaMedica FROM AsistenciaMedica WHERE coste BETWEEN ?1 AND ?2",
                Integer.class);
        q7.setParameter(1, 2000.0);
        q7.setParameter(2, 5000.0);
        for (Integer id : q7.getResultList()) {
            System.out.println(id);
        }

        System.out.println("\n8. Suma de importes");
        Query<Double> q8 = session.createQuery(
                "SELECT SUM(coste) FROM AsistenciaMedica", Double.class);
        System.out.println(q8.uniqueResult());

        System.out.println("\n9. Coste medio");
        Query<Double> q9 = session.createQuery(
                "SELECT AVG(coste) FROM AsistenciaMedica", Double.class);
        System.out.println(q9.uniqueResult());

        System.out.println("\n10. Número de seguros");
        Query<Long> q10 = session.createQuery("SELECT COUNT(s) FROM Seguro s", Long.class);
        System.out.println(q10.uniqueResult());

        System.out.println("\n11. Número de asistencias de cada seguro");
        Query<Object[]> q11 = session.createQuery(
                "SELECT s.idSeguro, COUNT(a) FROM Seguro s LEFT JOIN s.asistencias a " +
                "GROUP BY s.idSeguro ORDER BY s.idSeguro", Object[].class);
        for (Object[] fila : q11.getResultList()) {
            System.out.println("Seguro " + fila[0] + ": " + fila[1]);
        }

        System.out.println("\n12. Consulta SQL nativa");
        Query<Seguro> q12 = session.createNativeQuery("SELECT * FROM seguro", Seguro.class);
        for (Seguro seguro : q12.getResultList()) {
            System.out.println(seguro);
        }
        session.close();
    }
}
