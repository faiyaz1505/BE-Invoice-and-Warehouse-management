package com.IMS.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class InvoiceCounter {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String Id;
    private Long invoiceNo;
    private Long quotationNo;
    private Long proformaNo;

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public Long getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(Long invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public Long getQuotationNo() {
        return quotationNo;
    }

    public void setQuotationNo(Long quotationNo) {
        this.quotationNo = quotationNo;
    }

    public Long getProformaNo() {
        return proformaNo;
    }

    public void setProformaNo(Long proformaNo) {
        this.proformaNo = proformaNo;
    }
}
