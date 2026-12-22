import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SessionFactory sf = HibernateUtil.getSessionFactory();
        Scanner sc = new Scanner(System.in);
        Session session = sf.openSession();
        Query<Cambio> query = session.createQuery(
                "FROM Cambio ORDER BY id", Cambio.class);
        List<Cambio> cambios = query.getResultList();
        session.close();

        for (Cambio cambio : cambios) {
            procesarCambio(sf, sc, cambio);
        }
        mostrarAlumnos(sf);
        sc.close();
        sf.close();
    }

    public static void procesarCambio(SessionFactory sf, Scanner sc, Cambio cambio) {
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();
        int matricula = cambio.getMatricula();
        try {
            Alumno alumno = session.get(Alumno.class, matricula);
            if (alumno == null) {
                System.out.println("No existe la matrícula " + matricula);
                System.out.print("¿Deseas darla de alta? (s/n): ");
                String respuesta = sc.nextLine();
                if (respuesta.equalsIgnoreCase("s")) {
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Apellido: ");
                    String apellido = sc.nextLine();
                    System.out.print("Nota: ");
                    int nota = Integer.parseInt(sc.nextLine());
                    alumno = new Alumno(matricula, nombre, apellido, nota);
                    session.persist(alumno);
                    tx.commit();
                    System.out.println("Alta de matrícula " + matricula);
                } else {
                    tx.rollback();
                    System.out.println("Matrícula " + matricula + " sin cambios.");
                }
            } else if (cambio.getTipo().equals("BJ")) {
                session.remove(alumno);
                tx.commit();
                System.out.println("Baja de matrícula " + matricula);
            } else if (cambio.getTipo().equals("MD")) {
                alumno.setNota(alumno.getNota() + cambio.getIncremento());
                session.merge(alumno);
                tx.commit();
                System.out.println("Matrícula " + matricula + ": nueva nota " + alumno.getNota());
            } else {
                tx.rollback();
                System.out.println("Tipo de cambio incorrecto: " + matricula);
            }
        } catch (Exception e) {
            tx.rollback();
            System.out.println("Error en matrícula " + matricula + ": " + e.getMessage());
        }
        session.close();
    }

    public static void mostrarAlumnos(SessionFactory sf) {
        Session session = sf.openSession();
        Query<Alumno> query = session.createQuery(
                "FROM Alumno ORDER BY id", Alumno.class);
        List<Alumno> alumnos = query.getResultList();
        System.out.println("\nALUMNOS ACTUALIZADOS:");
        for (Alumno alumno : alumnos) {
            System.out.println(alumno);
        }
        session.close();
    }
}
