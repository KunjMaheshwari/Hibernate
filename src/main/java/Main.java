import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {

    public static void main(String[] args) {

        Student s1 = new Student();
        s1.setAge(22);
        s1.setRollNo(21);
        s1.setStudentName("Kunj");
        
        Student s2 = null;

        // Load hibernate.cfg.xml and register annotated entity
        Configuration cfg = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Student.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();

            // Hibernate 6 → use persist()
            session.persist(s1);

            transaction.commit();
            System.out.println("Saved: " + s1);
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
            sf.close();
        }
    }
}