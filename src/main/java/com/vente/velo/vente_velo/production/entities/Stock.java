package com.vente.velo.vente_velo.production.entities;

import com.vente.velo.vente_velo.vente.entities.Magasin;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "stock")
public class Stock {
    @Id
    private StockId id;
    
    @Column(name="quantite")
    private Integer quantite;       
}
