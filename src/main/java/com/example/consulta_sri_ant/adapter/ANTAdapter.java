package com.example.consulta_sri_ant.adapter;

import com.example.consulta_sri_ant.client.ANTClient;
import com.example.consulta_sri_ant.model.PuntosInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ANTAdapter {

    private final ANTClient antClient;

    public PuntosInfo obtenerPuntos(String cedula, String placa) {
        String html = antClient.consultarPuntosHtml(cedula, placa);

        // Aquí deberías parsear el HTML real de la ANT.
        // Para la práctica, simulamos el resultado:
        PuntosInfo info = new PuntosInfo();
        info.setCedula(cedula);
        info.setPlaca(placa);
        info.setPuntos(30); // valor simulado
        info.setUltimoUpdate(java.time.LocalDateTime.now().toString());

        return info;
    }
}
