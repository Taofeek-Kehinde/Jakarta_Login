package com.example;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;



@Path("/login")
public class LoginResponse {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getLoginCredentials() {
        String json = "{" +
                      "\"username\": \"admin\"," +
                      "\"password\": \"password123\"" +
                      "}";

        return Response.ok(json, MediaType.APPLICATION_JSON).build();
    }
}


