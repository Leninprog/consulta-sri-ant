package com.example.consulta_sri_ant.service;

import com.example.consulta_sri_ant.client.SRIClient;
import com.example.consulta_sri_ant.model.VehiculoInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VehiculoService {

    private final SRIClient sriClient;

    public VehiculoInfo obtenerVehiculo(String placa) {
        return sriClient.obtenerVehiculoPorPlaca(placa);
    }
}
