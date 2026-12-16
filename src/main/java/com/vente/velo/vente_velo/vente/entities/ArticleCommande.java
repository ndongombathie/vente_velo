package com.vente.velo.vente_velo.vente.entities;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "article_commande")
public class ArticleCommande {

    @EmbeddedId
    private ArticleCommandeId id;

    @Column(name = "QUANTITE", nullable = false)
    private Integer quantite;

    @Column(name = "PRIX_DEPART", nullable = false)
    private double prixDepart;

    @Column(name = "REMISE", nullable = false)
    private double remise;
}
