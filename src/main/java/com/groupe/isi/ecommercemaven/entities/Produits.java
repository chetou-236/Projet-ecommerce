package com.groupe.isi.ecommercemaven.entities;

import lombok.*;

import javax.persistence.*;

@Entity
@Table(name = "produits")
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Produits {
    @Id
    private  String ref;
    private  String name;
    private  double stock;

    @ManyToOne
    private Users user;

}
