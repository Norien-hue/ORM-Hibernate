package dao;

import model.Personaje;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import util.HibernateUtil;

import java.util.List;

public class PersonajeDAO {

    public void guardar(Personaje personaje) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(personaje);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public Personaje obtenerPorId(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Personaje.class, id);
        }
    }

    public List<Personaje> obtenerTodos() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Personaje", Personaje.class).list();
        }
    }

    public void actualizar(Personaje personaje) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(personaje);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public void eliminar(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Personaje personaje = session.get(Personaje.class, id);
            if (personaje != null) {
                session.delete(personaje);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public List<Personaje> buscarPorRaza(Long razaId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Personaje> query = session.createQuery(
                    "from Personaje where raza.id = :razaId", Personaje.class);
            query.setParameter("razaId", razaId);
            return query.list();
        }
    }

    public List<Personaje> buscarPorRangoNivelPoder(Double min, Double max) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Personaje> query = session.createQuery(
                    "from Personaje where nivelPoder between :min and :max", Personaje.class);
            query.setParameter("min", min);
            query.setParameter("max", max);
            return query.list();
        }
    }

    public List<Personaje> buscarPorArma(String arma) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Personaje> query = session.createQuery(
                    "from Personaje where armaPrincipal = :arma", Personaje.class);
            query.setParameter("arma", arma);
            return query.list();
        }
    }

    public List<Personaje> obtenerMasPoderosos(int limite) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Personaje> query = session.createQuery(
                    "from Personaje order by nivelPoder desc", Personaje.class);
            query.setMaxResults(limite);
            return query.list();
        }
    }
}