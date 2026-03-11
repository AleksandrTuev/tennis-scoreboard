package com.dev.tennisscoreboard.dao;

import com.dev.tennisscoreboard.model.Player;
import com.dev.tennisscoreboard.util.HibernateSessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Optional;

public class PlayerRepository {
    public Integer save(String name) {
        try (Session session = HibernateSessionFactory.getSession()) {
            Transaction transaction = session.beginTransaction();
            try {
                Player player = new Player(name);
                session.persist(player);
                transaction.commit();
                return player.getId();
            } catch (Exception e) {
                if (transaction.isActive()) transaction.rollback();
                throw e;
            }
        }
    }

    public Optional<Player> findByName(String name) {
        try (Session session = HibernateSessionFactory.getSession()) {
            session.setDefaultReadOnly(true);
            Transaction transaction = session.beginTransaction();
            try {
                return session.createQuery("from Player where name = :name", Player.class)
                        .setParameter("name", name)
                        .uniqueResultOptional();
            } catch (Exception e) {
                if (transaction.isActive()) transaction.rollback();
                throw e;
            }
        }
    }
}
