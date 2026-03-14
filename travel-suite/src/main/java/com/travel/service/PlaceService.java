package com.travel.service;

import jakarta.ejb.Stateless;
import jakarta.persistence.*;
import java.util.List;
import com.travel.entity.Place;

@Stateless
public class PlaceService {

    @PersistenceContext(unitName = "travelPU")
    EntityManager em;

    public Place create(Place place) {
        em.persist(place);
        return place;
    }

    public List<Place> findAll() {
        return em.createQuery("SELECT p FROM Place p", Place.class).getResultList();
    }

    public Place find(Long id) {
        return em.find(Place.class, id);
    }

    public void delete(Long id) {
        Place p = em.find(Place.class, id);
        if (p != null) {
            em.remove(p);
        }
    }

    public Place update(Place place) {
        return em.merge(place);
    }
}
