package com.travel.api;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import java.util.List;
import com.travel.service.PlaceService;
import com.travel.entity.Place;

@Path("/places")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PlaceController {

    @EJB
    PlaceService service;

    @GET
    public Response all() {
        List<Place> places = service.findAll();
        return Response.ok(places).build();
    }

    @POST
    public Response create(Place place) {
        Place created = service.create(place);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    @GET
    @Path("/{id}")
    public Response find(@PathParam("id") Long id) {
        Place place = service.find(id);
        if (place == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(place).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        service.delete(id);
        return Response.noContent().build();
    }
}
