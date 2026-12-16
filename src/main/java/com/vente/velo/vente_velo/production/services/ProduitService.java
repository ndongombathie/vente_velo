package com.vente.velo.vente_velo.production.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vente.velo.vente_velo.production.entities.Produit;
import com.vente.velo.vente_velo.production.repositories.ProduitRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProduitService {
    private final ProduitRepository produitRepository;

    public List<Produit> getAllProduits() {
        
        return produitRepository.findAll();
    }
}
