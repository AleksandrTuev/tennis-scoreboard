//package com.dev.tennisscoreboard.repository;
//
//import com.dev.tennisscoreboard.model.Player;
//import lombok.Cleanup;
//import lombok.RequiredArgsConstructor;
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//
//import java.util.Optional;
//
//@RequiredArgsConstructor
//public class PlayerDao implements Dao<Integer, Player> {
//    private final SessionFactory sessionFactory;
//
//    @Override
//    public Player save(Player entity) {
//        //при сохранении возвращает ID игрока из БД TODO
//        @Cleanup Session session = sessionFactory.openSession();
//        session.persist(entity);
//        return entity;
//    }
//
//    //TODO убрать и пересмотреть логику
//    @Override
//    public void delete(Player entity) {
//        @Cleanup Session session = sessionFactory.openSession();
//        session.remove(entity);
//    }
//
//    //TODO убрать и пересмотреть логику
//    @Override
//    public void update(Player entity) {
//        @Cleanup Session session = sessionFactory.openSession();
//        session.merge(entity);
//    }
//
//    @Override
//    public Optional<Player> findById(Integer id) {
//        @Cleanup Session session = sessionFactory.openSession();
//        return Optional.of(session.find(Player.class, id));
//    }
//}
