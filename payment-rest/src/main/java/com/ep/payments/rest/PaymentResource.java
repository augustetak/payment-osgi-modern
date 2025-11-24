package com.ep.payments.rest;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import com.ep.payments.api.PaymentService;

@Component(
   service = PaymentResource.class,
   property = {"osgi.jaxrs.resource=true"}
)
@Path("/payments")
public class PaymentResource {

    @Reference
    PaymentService service;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String test() {
        return service.pay("demo", 10.5);
    }
}
