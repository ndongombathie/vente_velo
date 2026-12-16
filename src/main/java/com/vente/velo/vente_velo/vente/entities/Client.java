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
@Table(name = "CLIENT")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Client extends Personne {
    
    @Embedded
    private Adresse contact;

    @Column(name="ETAT", nullable = true)
    private String etat;
    
    @Column(name="CODE_ZIP", nullable = true)
    private String codeZip;
}   
