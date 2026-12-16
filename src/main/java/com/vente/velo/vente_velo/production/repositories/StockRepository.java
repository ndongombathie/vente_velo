package com.vente.velo.vente_velo.production.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vente.velo.vente_velo.production.entities.Stock;
import com.vente.velo.vente_velo.production.entities.StockId;

public interface StockRepository extends JpaRepository<Stock, StockId> {
        
}
