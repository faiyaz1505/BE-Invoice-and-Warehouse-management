package com.IMS.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IMS.entity.Invoice;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;


public interface InvoiceRepository extends JpaRepository<Invoice,Long> {


    @Query("""
       SELECT a
       FROM Invoice a
       WHERE (:type IS NULL OR :type = '' OR LOWER(a.invoiceType) LIKE LOWER(CONCAT('%', :type, '%')))
         AND (:invNo IS NULL OR :invNo = '' OR LOWER(a.invoiceNumber) LIKE LOWER(CONCAT('%', :invNo, '%')))
         AND (:customerName IS NULL OR :customerName = '' OR LOWER(a.billTo.name) LIKE LOWER(CONCAT('%', :customerName, '%')))
         AND (:date IS NULL OR a.date = :date)
         AND (:state IS NULL OR :state = '' OR LOWER(a.state) LIKE LOWER(CONCAT('%', :state, '%')))
         AND (:totalAmt IS NULL OR a.grandTotal = :totalAmt) order by date

       """)
//    List<Invoice> filterInvoices(String type, String invNo, String customerName, LocalDate date, String state, Double totalAmt, int offset, int limit);

    List<Invoice> filterInvoices(String type, String invNo, String customerName, LocalDate date, String state, Double totalAmt);


	
}
