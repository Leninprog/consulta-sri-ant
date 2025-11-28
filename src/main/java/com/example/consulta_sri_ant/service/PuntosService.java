package com.example.consulta_sri_ant.service;

import com.example.consulta_sri_ant.adapter.ANTAdapter;
import com.example.consulta_sri_ant.model.PuntosInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PuntosService {

    private final ANTAdapter antAdapter;
    private final CacheService cacheService;

    public PuntosInfo obtenerPuntos(String cedula, String placa) {

        // 1) Primero intento en caché
        return cacheService.obtenerPuntosDesdeCache(cedula, placa)
                .orElseGet(() -> {
                    // 2) Si no hay en caché, voy a la ANT
                    PuntosInfo info = antAdapter.obtenerPuntos(cedula, placa);

                    // 3) Guardo en caché para futuros llamados
                    cacheService.guardarPuntos(info);

                    return info;
                });
    }
}
