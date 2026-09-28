package com.assurance.platform.transaction;

import com.assurance.platform.organization.Organization;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name="transactions", indexes={
    @Index(name="idx_tx_org", columnList="organization_id"),
    @Index(name="idx_tx_supplier", columnList="supplier_code"),
    @Index(name="idx_tx_invoice", columnList="invoice_number")
})
public class TransactionRecord {
    @Id @GeneratedValue(strategy=GenerationType.UUID)
    private UUID id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="organization_id", nullable=false)
    private Organization organization;
    @Column(nullable=false) private String transactionNumber;
    @Column(nullable=false) private String supplierCode;
    @Column(nullable=false) private String supplierName;
    @Column(nullable=false) private String invoiceNumber;
    @Column(nullable=false) private LocalDate transactionDate;
    @Column(nullable=false, precision=18, scale=2) private BigDecimal amount;
    @Column(nullable=false) private String category;
    @Column(nullable=false) private String status;

    public UUID getId(){return id;}
    public Organization getOrganization(){return organization;}
    public void setOrganization(Organization v){organization=v;}
    public String getTransactionNumber(){return transactionNumber;}
    public void setTransactionNumber(String v){transactionNumber=v;}
    public String getSupplierCode(){return supplierCode;}
    public void setSupplierCode(String v){supplierCode=v;}
    public String getSupplierName(){return supplierName;}
    public void setSupplierName(String v){supplierName=v;}
    public String getInvoiceNumber(){return invoiceNumber;}
    public void setInvoiceNumber(String v){invoiceNumber=v;}
    public LocalDate getTransactionDate(){return transactionDate;}
    public void setTransactionDate(LocalDate v){transactionDate=v;}
    public BigDecimal getAmount(){return amount;}
    public void setAmount(BigDecimal v){amount=v;}
    public String getCategory(){return category;}
    public void setCategory(String v){category=v;}
    public String getStatus(){return status;}
}
