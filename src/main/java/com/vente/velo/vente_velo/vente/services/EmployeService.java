package com.vente.velo.vente_velo.vente.services;

import java.util.List;
import org.springframework.stereotype.Service;
import com.vente.velo.vente_velo.vente.entities.Employe;
import com.vente.velo.vente_velo.vente.repositories.EmployeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeService {
    private final EmployeRepository employeRepository;

    public List<Employe> getAll(){
        return employeRepository.findAll();
    }
}
