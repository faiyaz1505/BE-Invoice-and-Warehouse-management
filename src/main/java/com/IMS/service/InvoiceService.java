package com.IMS.service;

import com.IMS.entity.Invoice;
import com.IMS.entity.InvoiceCounter;
import com.IMS.entity.Product;
import com.IMS.repository.InvoiceCounterRepo;
import com.IMS.repository.InvoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class InvoiceService {


    @Autowired
    private InvoiceRepository repository;

    @Autowired
    private InvoiceCounterRepo counter;

    public Invoice save(Invoice invoice, boolean saveFlag) {

        double subtotal = 0;
        for (Product product : invoice.getProducts()) {
            double total = product.getQuantity() * product.getPrice();
            product.setTotal(total);
            subtotal += total;
        }
        invoice.setSubtotal(subtotal);
        double gstAmount = 0;
        if (invoice.getIgst()) {
            gstAmount = subtotal * 0.18;
        } else {
            gstAmount = subtotal * 0.18;
        }
        invoice.setGstAmount(gstAmount);
        invoice.setGrandTotal(subtotal + gstAmount);
        if (saveFlag) {
            generateInvoiceNumber(invoice);
        }
        return repository.save(invoice);
    }

    private void generateInvoiceNumber(Invoice invoice) {
        String type = "";
        int number = 0;

        int year = LocalDate.now().getYear();
        InvoiceCounter invoiceCounter = counter.findAll().get(0);
        switch (invoice.getInvoiceType()) {
            case "Invoice" -> {
                type = "INV-" + year + "-" + String.format("%03d", invoiceCounter.getInvoiceNo());
                invoiceCounter.setInvoiceNo(invoiceCounter.getInvoiceNo() + 1);
                break;
            }
            case "Proforma Invoice" -> {
                type = "PFI-" + year + "-" + String.format("%03d", invoiceCounter.getProformaNo());
                invoiceCounter.setProformaNo(invoiceCounter.getProformaNo() + 1);
                break;
            }
            case "Quotation" -> {
                type = "QUO-" + year + "-" + String.format("%03d", invoiceCounter.getQuotationNo());
                invoiceCounter.setQuotationNo(invoiceCounter.getQuotationNo() + 1);
                break;
            }
        }
        ;
        counter.save(invoiceCounter);//update number counter
        invoice.setInvoiceNumber(type);
    }

    public List<Invoice> getAll(String type, String invNo, String customerName, LocalDate date, String state, Double totalAmt
//    		, int offset, int limit
    		) {
//        return repository.filterInvoices(type,invNo,customerName,date,state,totalAmt, offset, limit);

        return repository.filterInvoices(type,invNo,customerName,date,state,totalAmt);

    }

    public Invoice getById(Long id) {
        return repository.findById(id)
                .orElseThrow();
    }

    public Invoice update(Long id, Invoice invoice) {
        invoice.setId(id);
        return save(invoice, false);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

}
