package com.vente.velo.vente_velo.vente.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.vente.velo.vente_velo.vente.entities.Employe;
import com.vente.velo.vente_velo.vente.services.EmployeService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequiredArgsConstructor
@RequestMapping("/employe")
public class EmployeController {
    private final EmployeService employeService;



    @GetMapping("")
    public List<Employe> getAll() {
        return employeService.getAll();
    }
    

}
