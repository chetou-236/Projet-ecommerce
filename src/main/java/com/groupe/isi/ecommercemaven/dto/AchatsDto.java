package com.groupe.isi.ecommercemaven.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.function.Supplier;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AchatsDto  {
    private Long id;
    private Date dateP;
    private double quantity;
    private ProduitsDto product;
    private UsersDto user;
}
