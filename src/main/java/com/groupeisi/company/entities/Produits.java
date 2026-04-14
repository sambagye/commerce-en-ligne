package com.groupeisi.company.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "produits")
public class Produits {

    @Id
    @Column(name = "ref", nullable = false, length = 50)
    private String ref;

    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column(name = "stock", nullable = false)
    private double stock;

    public Produits() {}

    public Produits(String ref, String name, double stock) {
        this.ref = ref;
        this.name = name;
        this.stock = stock;
    }

    public String getRef() { return ref; }
    public void setRef(String ref) { this.ref = ref; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getStock() { return stock; }
    public void setStock(double stock) { this.stock = stock; }
}
