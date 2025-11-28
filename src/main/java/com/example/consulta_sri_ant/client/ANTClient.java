package com.example.consulta_sri_ant.client;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class ANTClient {

    private final RestTemplate restTemplate;

    private static final String URL_ANT =
            "https://consultaweb.ant.gob.ec/PortalWEB/paginas/clientes/clp_grid_citaciones.jsp";

    public String consultarPuntosHtml(String cedula, String placa) {
        // Construimos la URL a mano para evitar problemas con UriComponentsBuilder
        String url = URL_ANT
                + "?ps_tipo_identificacion=CED"
                + "&ps_identificacion=" + cedula
                + "&ps_placa=" + placa;

        return restTemplate.getForObject(url, String.class);
    }
}
