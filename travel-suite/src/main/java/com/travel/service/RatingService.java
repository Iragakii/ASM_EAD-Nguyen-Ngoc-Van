package com.travel.service;

import jakarta.ejb.Stateless;
import jakarta.persistence.*;
import java.util.List;
import com.travel.entity.Rating;

@Stateless
public class RatingService {

    @PersistenceContext(unitName = "travelPU")
    EntityManager em;

    public Rating create(Rating rating) {
        em.persist(rating);
        return rating;
    }

    public List<Rating> findAll() {
        return em.createQuery("SELECT r FROM Rating r", Rating.class).getResultList();
    }

    public Rating find(Long id) {
        return em.find(Rating.class, id);
    }

    public void delete(Long id) {
        Rating r = em.find(Rating.class, id);
        if (r != null) {
            em.remove(r);
        }
    }

    public Rating update(Rating rating) {
        return em.merge(rating);
    }
}
