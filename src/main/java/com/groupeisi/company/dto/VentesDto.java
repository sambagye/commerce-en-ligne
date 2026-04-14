package com.groupeisi.company.dto;

import java.util.Date;

public class VentesDto {

    private long id;
    private Date dateP;
    private double quantity;
    private String productRef;

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public Date getDateP() { return dateP; }
    public void setDateP(Date dateP) { this.dateP = dateP; }

    public double getQuantity() { return quantity; }
    public void setQuantity(double quantity) { this.quantity = quantity; }

    public String getProductRef() { return productRef; }
    public void setProductRef(String productRef) { this.productRef = productRef; }
}
