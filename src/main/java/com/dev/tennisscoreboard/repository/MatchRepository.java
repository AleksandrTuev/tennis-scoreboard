package com.dev.tennisscoreboard.repository;

import com.dev.tennisscoreboard.exception.DaoException;
import com.dev.tennisscoreboard.model.FinishedMatch;
import com.dev.tennisscoreboard.util.HibernateSessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class MatchRepository {
    private static final MatchRepository INSTANCE = new MatchRepository();

    private MatchRepository() {
    }

    public static MatchRepository getInstance() {
        return INSTANCE;
    }

    public void save(FinishedMatch match) {
        try (Session session = HibernateSessionFactory.getSession()) {
            Transaction transaction = session.beginTransaction();
            try {
                session.persist(match);
                session.getTransaction().commit();
            } catch (Exception e) {
                if (transaction.isActive()) transaction.rollback();
                throw new DaoException("failed to save data", e);
            }
        }
    }

    public List<FinishedMatch> findAll(int page, int limit) {
        try (Session session = HibernateSessionFactory.getSession()) {
            session.setDefaultReadOnly(true);

            Transaction transaction = session.beginTransaction();

            try {
                List<FinishedMatch> result = session.createQuery("select m from FinishedMatch m " +
                                                                 "join m.playerOne p1 " +
                                                                 "join m.playerTwo p2 " +
                                                                 "order by m.id desc", FinishedMatch.class)
                        .setMaxResults(limit)
                        .setFirstResult((page - 1) * limit)
                        .list();

                transaction.commit();
                return result;
            } catch (Exception e) {
                if (transaction.isActive()) transaction.rollback();
                throw new DaoException("error while fetching matches", e);
            }
        }
    }

    public List<FinishedMatch> findAllByFilter(String playerName, int page, int limit) {
        try (Session session = HibernateSessionFactory.getSession()) {
            session.setDefaultReadOnly(true);

            Transaction transaction = session.beginTransaction();

            try {
                List<FinishedMatch> result = session.createQuery("select m from FinishedMatch m " +
                                                                 "join m.playerOne p1 " +
                                                                 "join m.playerTwo p2 " +
                                                                 "where p1.name = :name or p2.name =:name " +
                                                                 "order by m.id desc", FinishedMatch.class)
                        .setParameter("name", playerName)
                        .setMaxResults(limit)
                        .setFirstResult((page - 1) * limit)
                        .list();

                transaction.commit();
                return result;
            } catch (Exception e) {
                if (transaction.isActive()) transaction.rollback();
                throw new DaoException("error while fetching matches", e);
            }
        }
    }

    public long countAll() {
        try (Session session = HibernateSessionFactory.getSession()) {
            session.setDefaultReadOnly(true);
            Transaction transaction = session.beginTransaction();
            try {
                int count = session.createQuery("from FinishedMatch", FinishedMatch.class)
                        .list()
                        .size();
                transaction.commit();

                return count;
            } catch (Exception e) {
                if (transaction.isActive()) transaction.rollback();
                throw new DaoException("error while fetching matches", e);
            }
        }
    }

    public long countAllByFilter(String playerName) {
        try (Session session = HibernateSessionFactory.getSession()) {
            session.setDefaultReadOnly(true);
            Transaction transaction = session.beginTransaction();
            try {
                int count = session.createQuery("select m from FinishedMatch m " +
                                                "join m.playerOne p1 " +
                                                "join m.playerTwo p2 " +
                                                "where p1.name = :name or p2.name =:name ", FinishedMatch.class)
                        .setParameter("name", playerName)
                        .list()
                        .size();
                transaction.commit();

                return count;
            } catch (Exception e) {
                if (transaction.isActive()) transaction.rollback();
                throw new DaoException("error while fetching matches", e);
            }
        }
    }
}
