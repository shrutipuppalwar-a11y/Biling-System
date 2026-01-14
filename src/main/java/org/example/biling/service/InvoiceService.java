package org.example.biling.service;

import org.example.biling.dto.InvoiceRequestDTO;
import org.example.biling.model.Invoice;

import java.util.List;

public interface InvoiceService {
    Invoice createInvoice(InvoiceRequestDTO invoiceRequestDTO);
    Invoice getInvoiceById(long invoiceId);
    List<Invoice> getAllInvoice();
   Invoice getInvoiceByCustomerId(long customerId);

}
