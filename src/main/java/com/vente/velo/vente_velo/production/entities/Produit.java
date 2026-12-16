package com.vente.velo.vente_velo.production.entities;

import java.util.List;

import com.vente.velo.vente_velo.vente.entities.Magasin;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "produit")
public class Produit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
  
    @Column(name="nom", nullable = false)
    private String nom;

    @ManyToOne
    @JoinColumn(name = "marque_id", nullable = false)
    private Marque marque;
    

    @ManyToOne
    @JoinColumn(name = "categorie_id", nullable = false)
    private Categorie categorie;
    

    @Column(name="annee_model", nullable = false)
    private int anneeModel;

    @Column(name="prix_depart", nullable = false)
    private double prixDepart;

    @ManyToMany
    @JoinTable(name = "stock",
        joinColumns = @JoinColumn(name = "produit_id"),
        inverseJoinColumns = @JoinColumn(name = "magasin_id"))
    private List<Magasin> magasins;
   
}
