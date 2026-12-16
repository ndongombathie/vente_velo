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
@Table(name = "commande")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Commande {
    @Id 
    private Long numero;

    @OneToOne
    @JoinColumn(name="client_id",nullable = true)
    private Client client;
   
    @Column(name="statut", nullable = false)
    private int statut;
    
    @Column(name="date_commande", nullable = false)
    private LocalDateTime dateCommande;

    @Column(name="date_livraison_voulue", nullable = false)
    private LocalDateTime dateLivraisonVoulue;

    @Column(name="date_livraison", nullable = false)
    private LocalDateTime dateLivraison;

    @OneToOne
    @JoinColumn(name="magasin_id",nullable = false)
    private Magasin magasin;

    @OneToOne
    @JoinColumn(name="vendeur_id",nullable = false)
    private Employe employe;

    @ManyToMany
    @JoinTable(name = "article_commande",
        joinColumns=@JoinColumn(name="commande_id")
    )
    private  List<Produit> produit;

}
