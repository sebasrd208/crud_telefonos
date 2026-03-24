package com.example.telefonos.dominio;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "TELEFONOS_BD")
@Data
public class Telefono {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String marca;
    private String categoria;
    private double precio;

}
