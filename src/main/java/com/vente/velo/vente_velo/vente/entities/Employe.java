package com.vente.velo.vente_velo.vente.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="employe")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employe extends Personne {

    @Column(name="EMAIL", nullable = false)
    private String email;

    @Column(name="TELEPHONE", nullable = true)
    private String telephone;

    @Column(name="ACTIF", nullable = false)
    private String actif;

    @ManyToOne
    @JoinColumn(name="MAGASIN_ID",nullable = false)
    private Magasin magasin;


    @OneToOne
    @JoinColumn(name="MANAGER_ID",nullable = true)
    private Employe manager;
    
}
