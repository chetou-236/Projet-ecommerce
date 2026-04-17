package com.groupe.isi.ecommercemaven.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VentesDto {
    private Long id;
    private Date dateP;
    private double quantity;
    private ProduitsDto product;
    private UsersDto user;
}
