package com.travel.service;

import jakarta.ejb.Stateless;
import jakarta.persistence.*;
import java.util.List;
import com.travel.entity.Comment;

@Stateless
public class CommentService {

    @PersistenceContext(unitName = "travelPU")
    EntityManager em;

    public Comment create(Comment comment) {
        em.persist(comment);
        return comment;
    }

    public List<Comment> findAll() {
        return em.createQuery("SELECT c FROM Comment c", Comment.class).getResultList();
    }

    public Comment find(Long id) {
        return em.find(Comment.class, id);
    }

    public void delete(Long id) {
        Comment c = em.find(Comment.class, id);
        if (c != null) {
            em.remove(c);
        }
    }

    public Comment update(Comment comment) {
        return em.merge(comment);
    }
}
