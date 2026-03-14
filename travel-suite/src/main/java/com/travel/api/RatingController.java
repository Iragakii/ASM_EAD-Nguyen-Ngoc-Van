package com.travel.api;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import java.util.List;
import com.travel.service.RatingService;
import com.travel.entity.Rating;

@Path("/ratings")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class RatingController {

    @EJB
    RatingService service;

    @POST
    public Response create(Rating rating) {
        Rating created = service.create(rating);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    @GET
    public Response all() {
        List<Rating> ratings = service.findAll();
        return Response.ok(ratings).build();
    }

    @GET
    @Path("/{id}")
    public Response find(@PathParam("id") Long id) {
        Rating rating = service.find(id);
        if (rating == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(rating).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        service.delete(id);
        return Response.noContent().build();
    }
}
