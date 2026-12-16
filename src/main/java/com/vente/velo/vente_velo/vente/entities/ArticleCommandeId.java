package com.vente.velo.vente_velo.vente.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@Builder
public class ArticleCommandeId {

    @Column(name = "NUMERO_COMMANDE")
    private Integer numeroCommande;

    @Column(name = "LIGNE")
    private Integer ligne;
}
