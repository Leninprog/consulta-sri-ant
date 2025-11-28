package com.example.consulta_sri_ant.service;

import com.example.consulta_sri_ant.client.SRIClient;
import com.example.consulta_sri_ant.model.ContribuyenteInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ContribuyenteService {

    private final SRIClient sriClient;

    public ContribuyenteInfo obtenerInfoContribuyente(String ruc) {
        return sriClient.obtenerContribuyente(ruc);
    }
}
