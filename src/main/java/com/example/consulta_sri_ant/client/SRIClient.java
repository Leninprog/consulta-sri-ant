package com.example.consulta_sri_ant.client;

import com.example.consulta_sri_ant.model.ContribuyenteInfo;
import com.example.consulta_sri_ant.model.VehiculoInfo;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class SRIClient {

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    private static final String URL_EXISTE_CONTRIBUYENTE =
            "https://srienlinea.sri.gob.ec/sri-catastro-sujeto-servicio-internet/rest/ConsolidadoContribuyente/existePorNumeroRuc?numeroRuc={ruc}";

    private static final String URL_OBTENER_CONTRIBUYENTE =
            "https://srienlinea.sri.gob.ec/sri-catastro-sujeto-servicio-internet/rest/ConsolidadoContribuyente/obtenerPorNumerosRuc?ruc={ruc}";

    private static final String URL_OBTENER_VEHICULO =
            "https://srienlinea.sri.gob.ec/sri-matriculacion-vehicular-recaudacion-servicio-internet/rest/BaseVehiculo/obtenerPorNumeroPlacaOPorNumeroCampvOPorNumeroCpn?numeroPlacaCampvCpn={placa}";

    // 1) True/false: ¿es contribuyente?
    public boolean existeContribuyente(String ruc) {
        String response = restTemplate.getForObject(URL_EXISTE_CONTRIBUYENTE, String.class, ruc);
        if (response == null) return false;

        response = response.trim().toLowerCase();
        return "true".equals(response) || "1".equals(response);
    }

    // 2) Datos detallados del contribuyente
    public ContribuyenteInfo obtenerContribuyente(String ruc) {
        boolean existe = existeContribuyente(ruc);

        ContribuyenteInfo info = new ContribuyenteInfo();
        info.setContribuyente(existe);

        if (!existe) {
            // Si no es contribuyente, devolvemos solo la bandera en false
            return info;
        }

        String json = restTemplate.getForObject(URL_OBTENER_CONTRIBUYENTE, String.class, ruc);

        try {
            // Puedes dejar este print para ver el JSON en la consola (útil para debug)
            System.out.println("JSON SRI contribuyente = " + json);

            JsonNode root = objectMapper.readTree(json);

            // Si la respuesta es un array, tomamos el primer elemento
            JsonNode data;
            if (root.isArray() && root.size() > 0) {
                data = root.get(0);
            } else {
                data = root;
            }

            info.setRazonSocial(data.path("razonSocial").asText(""));
            info.setEstadoContribuyenteRuc(data.path("estadoContribuyenteRuc").asText(""));
            info.setActividadEconomicaPrincipal(data.path("actividadEconomicaPrincipal").asText(""));
            info.setTipoContribuyente(data.path("tipoContribuyente").asText(""));

        } catch (Exception e) {
            e.printStackTrace();
            info.setRazonSocial("");
            info.setEstadoContribuyenteRuc("");
            info.setActividadEconomicaPrincipal("");
            info.setTipoContribuyente("");
        }

        return info;
    }

    // 3) Datos del vehículo (de momento placeholder; luego lo mapeamos igual con JSON real)
    public VehiculoInfo obtenerVehiculoPorPlaca(String placa) {
        VehiculoInfo v = new VehiculoInfo();
        v.setPlaca(placa);
        v.setMarca("N/D");
        v.setModelo("N/D");
        v.setAnio("N/D");
        return v;
    }
}
