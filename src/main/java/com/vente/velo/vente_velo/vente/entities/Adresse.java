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
@Table(name = "contact")
public class Adresse {

    @Column(name="telephone", nullable = true)
    private String telephone;
    
    @Column(name="email", nullable = true)
    private String email;

    @Column(name="adresse", nullable = true)
    private String adresse;
    

    @Column(name="ville", nullable = true)
    private String ville;
}
