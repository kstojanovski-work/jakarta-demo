package com.example.jakartademo.guestbook.infrastructure.web;

import com.example.jakartademo.guestbook.application.GuestbookApplicationService;
import com.example.jakartademo.guestbook.application.GuestbookEntryView;
import com.example.jakartademo.guestbook.application.NewGuestbookEntryCommand;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/entries")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Transactional
public class GuestbookResource {

    @Inject
    GuestbookApplicationService guestbookApplicationService;

    @GET
    public List<GuestbookEntryView> getEntries() {
        return guestbookApplicationService.listEntries();
    }

    @POST
    public Response createEntry(@Valid NewGuestbookEntryRequest request) {
        GuestbookEntryView createdEntry = guestbookApplicationService.addEntry(
                new NewGuestbookEntryCommand(request.getAuthor(), request.getMessage()));
        return Response.status(Response.Status.CREATED).entity(createdEntry).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteEntry(@PathParam("id") Long id) {
        guestbookApplicationService.deleteEntry(id);
        return Response.noContent().build();
    }
}
