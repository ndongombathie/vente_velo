package com.vente.velo.vente_velo.production.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vente.velo.vente_velo.production.entities.Produit;
import com.vente.velo.vente_velo.production.services.ProduitService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/produits")
@RequiredArgsConstructor
public class ProduitController {
    private final ProduitService produitService;

    @GetMapping("")
    public List<Produit> getAllProduits() {
        return produitService.getAllProduits();
    }
}
