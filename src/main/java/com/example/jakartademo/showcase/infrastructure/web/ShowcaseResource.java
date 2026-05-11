package com.example.jakartademo.showcase.infrastructure.web;

import com.example.jakartademo.showcase.application.AdvanceShowcaseItemResult;
import com.example.jakartademo.showcase.application.ShowcaseApplicationService;
import com.example.jakartademo.showcase.application.ShowcaseDemoDataService;
import com.example.jakartademo.showcase.application.ShowcaseItemView;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/showcase")
@Produces(MediaType.APPLICATION_JSON)
@Transactional
public class ShowcaseResource {

    @Inject
    ShowcaseApplicationService showcaseApplicationService;

    @Inject
    ShowcaseDemoDataService showcaseDemoDataService;

    @GET
    public List<ShowcaseItemView> getItems() {
        return showcaseApplicationService.listItems();
    }

    @POST
    @Path("/{id}/advance")
    public AdvanceShowcaseItemResult advanceItem(@PathParam("id") Long id) {
        return showcaseApplicationService.advanceItem(id);
    }

    @POST
    @Path("/reset")
    public Response resetBoard() {
        showcaseDemoDataService.resetToDemoState();
        return Response.noContent().build();
    }
}
