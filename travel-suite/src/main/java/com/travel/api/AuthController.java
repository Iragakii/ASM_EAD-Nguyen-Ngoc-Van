package com.travel.api;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import com.travel.service.AuthService;
import com.travel.entity.User;

@Path("/auth")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AuthController {

    @EJB
    AuthService service;

    @POST
    @Path("/register")
    public Response register(User user) {
        try {
            User registered = service.register(user);
            return Response.status(Response.Status.CREATED).entity(registered).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
    }

    @POST
    @Path("/login")
    public Response login(User user) {
        User loggedIn = service.login(user.getUsername(), user.getPassword());
        if (loggedIn != null) {
            return Response.ok(loggedIn).build();
        }
        return Response.status(Response.Status.UNAUTHORIZED).build();
    }
}
