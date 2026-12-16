package com.vente.velo.vente_velo.vente.entities;

import java.time.LocalDateTime;
import java.util.List;

import com.vente.velo.vente_velo.production.entities.Produit;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "COMMANDE")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Commande {
    @Id 
    private Long numero;

    @OneToOne
    @JoinColumn(name="CLIENT_ID",nullable = true)
    private Client client;
   
    @Column(name="STATUT", nullable = false)
    private int statut;
    
    @Column(name="DATE_COMMANDE", nullable = false)
    private LocalDateTime dateCommande;

    @Column(name="DATE_LIVRAISON_VOULUE", nullable = false)
    private LocalDateTime dateLivraisonVoulue;

    @Column(name="DATE_LIVRAISON", nullable = false)
    private LocalDateTime dateLivraison;

    @OneToOne
    @JoinColumn(name="MAGASIN_ID",nullable = false)
    private Magasin magasin;

    @OneToOne
    @JoinColumn(name="VENDEUR_ID",nullable = false)
    private Employe employe;

    @ManyToMany
    @JoinTable(name = "ARTICLE_COMMANDE",
        joinColumns=@JoinColumn(name="COMMANDE_ID")
    )
    private  List<Produit> produit;

}
