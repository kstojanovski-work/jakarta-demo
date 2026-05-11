package com.example.jakartademo.demo.infrastructure.web;

import com.example.jakartademo.demo.application.DemoResetApplicationService;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;

@Path("/demo")
@Transactional
public class DemoResource {

    @Inject
    DemoResetApplicationService demoResetApplicationService;

    @POST
    @Path("/reset")
    public Response resetDemo() {
        demoResetApplicationService.resetDemo();
        return Response.noContent().build();
    }
}
