package com.example.consulta_sri_ant.model;

import lombok.Data;

@Data
public class ConsultaResponse {

    private String email;
    private ContribuyenteInfo contribuyente;
    private VehiculoInfo vehiculo;
    private PuntosInfo puntos;
}
