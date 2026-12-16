package com.vente.velo.vente_velo.production.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vente.velo.vente_velo.production.entities.Produit;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
    // Custom methods if needed
}
