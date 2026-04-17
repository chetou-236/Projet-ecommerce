package com.groupe.isi.ecommercemaven.entities;

import lombok.*;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "ventes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ventes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Date dateP;

    private double quantity;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Produits product;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private Users user;

}

