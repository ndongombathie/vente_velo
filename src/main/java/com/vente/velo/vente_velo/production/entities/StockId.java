package com.vente.velo.vente_velo.production.entities;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class StockId implements Serializable {
    @Column(name="magasin_id", nullable = false)
    private Long magasinId;
    
    @Column(name="produit_id", nullable = false)
    private Long produitId;
}
