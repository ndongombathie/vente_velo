package com.vente.velo.vente_velo.production.entities;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "stock")
public class Stock {
    @Id
    private StockId id;
    
    @Column(name="QUANTITE",nullable = true)
    private Integer quantite;       
}
