package com.vente.velo.vente_velo.vente.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "client")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Client extends Personne {
    
    @Embedded
    private Adresse contact;

    @Column(name="etat", nullable = true)
    private String etat;
    
    @Column(name="code_zip", nullable = true)
    private String codeZip;
}   
