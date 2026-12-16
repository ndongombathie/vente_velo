package com.vente.velo.vente_velo.vente.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@Builder
public class ArticleCommandeId {

    @Column(name = "numero_commande")
    private Integer numeroCommande;

    @Column(name = "ligne")
    private Integer ligne;
}
