package com.travel.api;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import java.util.List;
import com.travel.service.CommentService;
import com.travel.entity.Comment;

@Path("/comments")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class CommentController {

    @EJB
    CommentService service;

    @POST
    public Response create(Comment comment) {
        Comment created = service.create(comment);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    @GET
    public Response all() {
        List<Comment> comments = service.findAll();
        return Response.ok(comments).build();
    }

    @GET
    @Path("/{id}")
    public Response find(@PathParam("id") Long id) {
        Comment comment = service.find(id);
        if (comment == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(comment).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        service.delete(id);
        return Response.noContent().build();
    }
}
