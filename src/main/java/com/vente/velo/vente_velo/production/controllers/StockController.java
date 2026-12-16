package com.vente.velo.vente_velo.production.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vente.velo.vente_velo.production.entities.Stock;
import com.vente.velo.vente_velo.production.services.StockService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/stock")
@RequiredArgsConstructor
public class StockController {

    private final StockService stockService;

    @GetMapping("")
    public List<Stock> getStocks() {
        return stockService.AllStocks();
    }
    
        
}