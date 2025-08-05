package com.api.ferreteria.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idReserva;

    private String fechaEntrada;
    private String fechaSalida;
    private Double precio;
    private String formaPago;

    @ManyToOne
    @JoinColumn(name = "id_huesped")
    private Huesped huesped;
}
