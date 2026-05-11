package com.example.jakartademo.common.infrastructure.web;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import java.util.List;

@Provider
public class WebApplicationExceptionMapper implements ExceptionMapper<WebApplicationException> {

    @Context
    UriInfo uriInfo;

    @Override
    public Response toResponse(WebApplicationException exception) {
        Response originalResponse = exception.getResponse();
        Response.StatusType status = originalResponse.getStatusInfo();
        String message = exception.getMessage() == null || exception.getMessage().isBlank()
                ? status.getReasonPhrase()
                : exception.getMessage();

        ApiError error = new ApiError(
                status.getStatusCode(),
                status.getReasonPhrase(),
                message,
                uriInfo.getPath(),
                List.of()
        );

        return Response.status(status)
                .type(MediaType.APPLICATION_JSON)
                .entity(error)
                .build();
    }
}
