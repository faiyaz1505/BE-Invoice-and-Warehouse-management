package com.IMS.controller;

import com.IMS.entity.Invoice;
import com.IMS.service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/invoices")

public class InvoiceController {

    @Autowired
    private InvoiceService service;

    @PostMapping
    public Invoice save(@RequestBody Invoice invoice) {
        return service.save(invoice, true);
    }

    @GetMapping
    public List<Invoice> getAll(@RequestParam(required = false) String invoiceType, @RequestParam(required = false) String invoiceNumber,
                                @RequestParam(required = false) String customerName,@RequestParam(required = false) String state,
                                @RequestParam(required = false)LocalDate date,@RequestParam(required = false) Double amount
//                                ,@RequestParam(defaultValue = "0") int offset,
//                                @RequestParam(defaultValue = "10") int limit
                                ) {
//        return service.getAll(invoiceType,invoiceNumber,customerName,date,state,amount,offset,limit);
        return service.getAll(invoiceType,invoiceNumber,customerName,date,state,amount);
    }

    @GetMapping("/{id}")
    public Invoice getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Invoice update(@PathVariable Long id, @RequestBody Invoice invoice) {
        return service.update(id, invoice);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Invoice Deleted";
    }
}