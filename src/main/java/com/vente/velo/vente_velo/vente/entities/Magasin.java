package com.vente.velo.vente_velo.vente.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "magasin")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Magasin {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="nom", nullable = false)
    private  String nom;
     
    @Embedded
    private Adresse contact;

    @Column(name="etat", nullable = true)
    private String etat;
    
    @Column(name="code_zip", nullable = true)
    private String codeZip;

}
