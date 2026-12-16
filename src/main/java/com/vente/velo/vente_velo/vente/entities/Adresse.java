package com.vente.velo.vente_velo.vente.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "CONTACT")
public class Adresse {

    @Column(name="TELEPHONE", nullable = true)
    private String telephone;
    
    @Column(name="EMAIL", nullable = true)
    private String email;

    @Column(name="ADRESSE", nullable = true)
    private String adresse;
    

    @Column(name="VILLE", nullable = true)
    private String ville;
}
