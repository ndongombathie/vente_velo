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
  
    @Column(name="NOM", nullable = false)
    private String nom;

    @ManyToOne
    @JoinColumn(name = "MARQUE_ID", nullable = false)
    private Marque marque;
    

    @ManyToOne
    @JoinColumn(name = "CATEGORIE_ID", nullable = false)
    private Categorie categorie;
    

    @Column(name="ANNEE_MODEL", nullable = false)
    private int anneeModel;

    @Column(name="PRIX_DEPART", nullable = false)
    private double prixDepart;

    @ManyToMany
    @JoinTable(name = "STOCK",
        joinColumns = @JoinColumn(name = "PRODUIT_ID"),
        inverseJoinColumns = @JoinColumn(name = "MAGASIN_ID"))
    private List<Magasin> magasins;
   
}
