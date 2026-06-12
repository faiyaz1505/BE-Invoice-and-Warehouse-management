package com.IMS.repository;

import com.IMS.entity.Invoice;
import com.IMS.entity.InvoiceCounter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InvoiceCounterRepo extends JpaRepository<InvoiceCounter, String> {


}
