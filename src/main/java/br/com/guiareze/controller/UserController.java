package br.com.guiareze.controller;

import br.com.guiareze.entity.UserEntity;
import br.com.guiareze.service.UserService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;

import java.util.UUID;

@Path("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @POST
    public Response createUser(UserEntity userEntity) {
        return Response.status(Response.Status.CREATED)
                .entity(userService.createUser(userEntity))
                .build();
    }

    @PUT
    @Path("/{id}")
    public Response updateUser(@PathParam("id") UUID userId, UserEntity userEntity) {
        return Response.status(Response.Status.CREATED)
                .entity(userService.updateUser(userId, userEntity))
                .build();
    }

    @GET
    public Response findAll(@QueryParam("page") @DefaultValue("0") Integer page,
                            @QueryParam("size") @DefaultValue("10") Integer size) {
        return Response.ok(userService.findAll(page, size)).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") UUID id) {
        return Response.ok(userService.findById(id)).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteById(@PathParam("id") UUID id) {
        userService.deleteById(id);
        return Response.noContent().build();
    }

}
