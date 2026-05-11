package com.example.jakartademo.dashboard.infrastructure.web;

import com.example.jakartademo.dashboard.application.DashboardApplicationService;
import com.example.jakartademo.dashboard.application.DashboardView;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/message")
@Produces(MediaType.APPLICATION_JSON)
public class LegacyDashboardResource {

    @Inject
    DashboardApplicationService dashboardApplicationService;

    @GET
    public DashboardView getDashboard() {
        return dashboardApplicationService.loadDashboard();
    }
}
