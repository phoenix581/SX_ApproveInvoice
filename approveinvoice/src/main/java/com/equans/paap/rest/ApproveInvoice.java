package com.equans.paap.rest;

import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.MediaType;

import com.equans.paap.rest.service.UpdateInvoiceService;
import com.planonsoftware.jaxrs.api.v9.context.IJaxRsResourceContext;
import com.planonsoftware.platform.data.v1.ActionNotFoundException;
import com.planonsoftware.platform.data.v1.BusinessException;
import com.planonsoftware.platform.data.v1.FieldNotFoundException;

@Path("/invoiceApproval")
public class ApproveInvoice {
    @Context 
    IJaxRsResourceContext jaxrsContext;

    @PUT
    @Path("/approveInvoice/{invoiceCode}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response approveInvoice(@PathParam("invoiceCode") String invoiceCode) throws FieldNotFoundException, ActionNotFoundException, BusinessException {
        Response response = null;

        UpdateInvoiceService updateInvoiceService = new UpdateInvoiceService();
        updateInvoiceService.approveInvoice(jaxrsContext, invoiceCode);
        response = Response.ok().build();
        return response;
    }

    @PUT
    @Path("/rejectInvoice/{invoiceCode}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response rejectInvoice(@PathParam("invoiceCode") String invoiceCode) throws FieldNotFoundException, ActionNotFoundException, BusinessException {
        Response response = null;
        UpdateInvoiceService updateInvoiceService = new UpdateInvoiceService();
        updateInvoiceService.rejectInvoice(jaxrsContext, invoiceCode);
        response = Response.ok().build();
        return response;
    }
}


