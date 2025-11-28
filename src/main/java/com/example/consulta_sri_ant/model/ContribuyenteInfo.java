package com.example.consulta_sri_ant.model;

import lombok.Data;

@Data
public class ContribuyenteInfo {

    // Indica si la API existePorNumeroRuc dijo que es contribuyente
    private boolean contribuyente;

    private String razonSocial;
    private String estadoContribuyenteRuc;
    private String actividadEconomicaPrincipal;
    private String tipoContribuyente;
}
