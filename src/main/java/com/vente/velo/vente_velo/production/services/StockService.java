package com.vente.velo.vente_velo.production.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vente.velo.vente_velo.production.entities.Stock;
import com.vente.velo.vente_velo.production.repositories.StockRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StockService {

    private final StockRepository stockRepository;

    public List<Stock> AllStocks() {
        return stockRepository.findAll();
    }
    
}
