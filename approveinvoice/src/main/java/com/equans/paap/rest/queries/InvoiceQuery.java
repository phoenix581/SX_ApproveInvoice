package com.equans.paap.rest.queries;

import com.planonsoftware.platform.backend.querybuilder.v3.IQueryBuilder;
import com.planonsoftware.platform.backend.querybuilder.v3.IQueryDefinition;
import com.planonsoftware.platform.backend.querybuilder.v3.IQueryDefinitionContext;

public class InvoiceQuery implements IQueryDefinition {
    @Override
    public void create(IQueryBuilder invoice, IQueryDefinitionContext aContext) {
        invoice.addSearchField("Code");     
    }

    @Override
    public String getBOName() {
        return "Free3";
    }
}
