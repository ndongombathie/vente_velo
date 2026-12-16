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
@Table(name="name")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employe extends Personne {

    @Column(name="email", nullable = false)
    private String email;

    @Column(name="telephone", nullable = true)
    private String telephone;

    @Column(name="actif", nullable = false)
    private String actif;

    @ManyToOne
    @JoinColumn(name="magasin_id",nullable = false)
    private Magasin magasin;


    @OneToOne
    @JoinColumn(name="manager_id",nullable = true)
    private Employe manager;
    
}
