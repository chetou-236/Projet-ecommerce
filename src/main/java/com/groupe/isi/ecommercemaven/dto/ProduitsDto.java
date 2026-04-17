package com.groupe.isi.ecommercemaven.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProduitsDto
{
    private String ref;
    private String name;
    private double stock;
    private UsersDto user;
}
