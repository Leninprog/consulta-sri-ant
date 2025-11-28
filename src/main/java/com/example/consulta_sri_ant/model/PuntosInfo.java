package com.example.consulta_sri_ant.model;

import lombok.Data;

@Data
public class PuntosInfo {

    private String cedula;
    private String placa;
    private int puntos;
    private String ultimoUpdate; // fecha/hora del dato
}
