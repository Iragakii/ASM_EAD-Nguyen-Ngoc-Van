package com.travel.service;

import jakarta.ejb.Stateless;
import jakarta.persistence.*;
import java.util.List;
import com.travel.entity.Image;

@Stateless
public class ImageService {

    @PersistenceContext(unitName = "travelPU")
    EntityManager em;

    public Image create(Image image) {
        em.persist(image);
        return image;
    }

    public List<Image> findAll() {
        return em.createQuery("SELECT i FROM Image i", Image.class).getResultList();
    }

    public Image find(Long id) {
        return em.find(Image.class, id);
    }

    public void delete(Long id) {
        Image i = em.find(Image.class, id);
        if (i != null) {
            em.remove(i);
        }
    }

    public Image update(Image image) {
        return em.merge(image);
    }
}
