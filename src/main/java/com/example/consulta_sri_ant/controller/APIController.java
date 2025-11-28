package com.example.consulta_sri_ant.controller;

import com.example.consulta_sri_ant.model.ConsultaResponse;
import com.example.consulta_sri_ant.model.ContribuyenteInfo;
import com.example.consulta_sri_ant.model.PuntosInfo;
import com.example.consulta_sri_ant.model.VehiculoInfo;
import com.example.consulta_sri_ant.service.ContribuyenteService;
import com.example.consulta_sri_ant.service.PuntosService;
import com.example.consulta_sri_ant.service.VehiculoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // permite que React (otro puerto) llame al backend
public class APIController {

    private final ContribuyenteService contribuyenteService;
    private final VehiculoService vehiculoService;
    private final PuntosService puntosService;

    @GetMapping("/ping")
    public String ping() {
        return "OK";
    }

    // Endpoint principal: recibe email, ruc y placa y devuelve todo junto
    @PostMapping("/consulta-completa")
    public ConsultaResponse consultaCompleta(
            @RequestParam String email,
            @RequestParam String ruc,
            @RequestParam String placa) {

        ContribuyenteInfo contribuyente = contribuyenteService.obtenerInfoContribuyente(ruc);

        VehiculoInfo vehiculo = vehiculoService.obtenerVehiculo(placa);

        PuntosInfo puntos = puntosService.obtenerPuntos(ruc, placa);

        ConsultaResponse resp = new ConsultaResponse();
        resp.setEmail(email);
        resp.setContribuyente(contribuyente);
        resp.setVehiculo(vehiculo);
        resp.setPuntos(puntos);

        return resp;
    }
}
