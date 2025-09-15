package com.equans.paap.rest.service;

import com.planonsoftware.jaxrs.api.v9.context.IJaxRsResourceContext;
import com.planonsoftware.platform.data.v1.ActionNotFoundException;
import com.planonsoftware.platform.data.v1.BusinessException;
import com.planonsoftware.platform.data.v1.FieldNotFoundException;
import com.planonsoftware.platform.data.v1.IAction;
import com.planonsoftware.platform.data.v1.IActionListManager;
import com.planonsoftware.platform.data.v1.IBusinessObject;
import com.planonsoftware.platform.data.v1.IDatabaseQuery;
import com.planonsoftware.platform.data.v1.IResultSet;
import com.planonsoftware.platform.data.v1.IStateChange;
import com.planonsoftware.platform.data.v1.Operator;

public class UpdateInvoiceService {

    public void approveInvoice(final IJaxRsResourceContext context, final String invoiceCode) throws BusinessException, FieldNotFoundException, ActionNotFoundException {

        IDatabaseQuery query = context.getDataService().getPVDatabaseQuery("InvoiceQuery");
        query.getStringSearchExpression("Code", Operator.EQUAL).addValue(invoiceCode);

        IResultSet resultset = query.execute();

        if (resultset.next()) {
            IBusinessObject invoice = context.getDataService().getActionListManager("Free3").executeRead(resultset.getPrimaryKeyAsLong());
            if (invoice != null) {
                IStateChange stateChange = invoice.getStateChange("UsrInvoiceExtChkd");
                invoice = invoice.executeStateChange(stateChange);
                invoice.executeSave();
            }
        }
        
    }

    public void rejectInvoice(final IJaxRsResourceContext context, final String invoiceCode) throws BusinessException, FieldNotFoundException, ActionNotFoundException {

        IDatabaseQuery query = context.getDataService().getPVDatabaseQuery("InvoiceQuery");
        query.getStringSearchExpression("Code", Operator.EQUAL).addValue(invoiceCode);

        IResultSet resultset = query.execute();

        if (resultset.next()) {
            IBusinessObject invoice = context.getDataService().getActionListManager("Free3").executeRead(resultset.getPrimaryKeyAsLong());
            if (invoice != null) {
                IStateChange stateChange = invoice.getStateChange("UsrInvoiceNotChkd");
                invoice = invoice.executeStateChange(stateChange);
                invoice.executeSave();
            }
        }
        
    }

}
