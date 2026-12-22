import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SessionFactory sf = HibernateUtil.getSessionFactory();
        int opcion;
        do {
            System.out.println("\n1. Añadir localidad");
            System.out.println("2. Consultar localidad");
            System.out.println("3. Actualizar censo");
            System.out.println("4. Eliminar localidad");
            System.out.println("5. Mostrar todas las localidades");
            System.out.println("6. Salir");
            System.out.print("Opción: ");
            opcion = Integer.parseInt(sc.nextLine());
            switch (opcion) {
                case 1: anadir(sf, sc); break;
                case 2: consultar(sf, sc); break;
                case 3: actualizar(sf, sc); break;
                case 4: eliminar(sf, sc); break;
                case 5: listar(sf); break;
                case 6: System.out.println("Fin del programa."); break;
                default: System.out.println("Opción incorrecta.");
            }
        } while (opcion != 6);
        sf.close();
        sc.close();
    }

    public static void anadir(SessionFactory sf, Scanner sc) {
        System.out.print("Código: ");
        String codigo = sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Censo: ");
        int censo = Integer.parseInt(sc.nextLine());
        System.out.print("Habitantes: ");
        int habitantes = Integer.parseInt(sc.nextLine());
        System.out.print("Provincia: ");
        String provincia = sc.nextLine();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();
        try {
            Localidad localidad = new Localidad(codigo, nombre, censo, habitantes, provincia);
            session.persist(localidad);
            tx.commit();
            System.out.println("Localidad " + codigo + " añadida.");
        } catch (Exception e) {
            tx.rollback();
            System.out.println("Error: " + e.getMessage());
        }
        session.close();
    }

    public static void consultar(SessionFactory sf, Scanner sc) {
        System.out.print("Código: ");
        String codigo = sc.nextLine();
        Session session = sf.openSession();
        Localidad localidad = session.get(Localidad.class, codigo);
        if (localidad != null) {
            System.out.println(localidad);
        } else {
            System.out.println("La localidad no existe.");
        }
        session.close();
    }

    public static void actualizar(SessionFactory sf, Scanner sc) {
        System.out.print("Código: ");
        String codigo = sc.nextLine();
        System.out.print("Nuevo censo: ");
        int censo = Integer.parseInt(sc.nextLine());
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();
        try {
            Localidad localidad = session.get(Localidad.class, codigo);
            if (localidad != null) {
                localidad.setCenso(censo);
                session.merge(localidad);
                tx.commit();
                System.out.println("Censo actualizado: " + localidad);
            } else {
                tx.rollback();
                System.out.println("La localidad no existe.");
            }
        } catch (Exception e) {
            tx.rollback();
            System.out.println("Error: " + e.getMessage());
        }
        session.close();
    }

    public static void eliminar(SessionFactory sf, Scanner sc) {
        System.out.print("Código: ");
        String codigo = sc.nextLine();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();
        try {
            Localidad localidad = session.get(Localidad.class, codigo);
            if (localidad != null) {
                session.remove(localidad);
                tx.commit();
                System.out.println("Localidad " + codigo + " eliminada.");
            } else {
                tx.rollback();
                System.out.println("La localidad no existe.");
            }
        } catch (Exception e) {
            tx.rollback();
            System.out.println("Error: " + e.getMessage());
        }
        session.close();
    }

    public static void listar(SessionFactory sf) {
        Session session = sf.openSession();
        Query<Localidad> query = session.createQuery(
                "FROM Localidad ORDER BY codLoc", Localidad.class);
        List<Localidad> localidades = query.getResultList();
        for (Localidad localidad : localidades) {
            System.out.println(localidad);
        }
        session.close();
    }
}
