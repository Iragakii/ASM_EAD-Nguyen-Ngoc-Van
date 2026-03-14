package com.travel.api;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import java.util.List;
import com.travel.service.ImageService;
import com.travel.entity.Image;

@Path("/images")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ImageController {

    @EJB
    ImageService service;

    @POST
    public Response create(Image image) {
        Image created = service.create(image);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    @GET
    public Response all() {
        List<Image> images = service.findAll();
        return Response.ok(images).build();
    }

    @GET
    @Path("/{id}")
    public Response find(@PathParam("id") Long id) {
        Image image = service.find(id);
        if (image == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(image).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        service.delete(id);
        return Response.noContent().build();
    }
}
