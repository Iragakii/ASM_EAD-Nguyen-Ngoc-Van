package com.travel.service;

import jakarta.ejb.Stateless;
import jakarta.persistence.*;
import com.travel.entity.User;
import java.util.List;

@Stateless
public class AuthService {

    @PersistenceContext(unitName = "travelPU")
    EntityManager em;

    public User register(User user) {
        em.persist(user);
        return user;
    }

    public User login(String username, String password) {
        try {
            TypedQuery<User> q = em.createQuery(
                "SELECT u FROM User u WHERE u.username = :username AND u.password = :password", User.class);
            q.setParameter("username", username);
            q.setParameter("password", password);
            return q.getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }
}
