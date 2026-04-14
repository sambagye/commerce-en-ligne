package com.groupeisi.company.entities;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "ventes")
public class Ventes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Temporal(TemporalType.DATE)
    @Column(name = "date_p")
    private Date dateP;

    @Column(name = "quantity", nullable = false)
    private double quantity;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "product_ref", referencedColumnName = "ref", nullable = false)
    private Produits product;

    public Ventes() {}

    public Ventes(long id, Date dateP, double quantity, Produits product) {
        this.id = id;
        this.dateP = dateP;
        this.quantity = quantity;
        this.product = product;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public Date getDateP() { return dateP; }
    public void setDateP(Date dateP) { this.dateP = dateP; }

    public double getQuantity() { return quantity; }
    public void setQuantity(double quantity) { this.quantity = quantity; }

    public Produits getProduct() { return product; }
    public void setProduct(Produits product) { this.product = product; }
}
