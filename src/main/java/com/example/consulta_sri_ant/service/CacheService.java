package com.example.consulta_sri_ant.service;

import com.example.consulta_sri_ant.model.PuntosInfo;
import com.example.consulta_sri_ant.repository.CacheRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CacheService {

    private final CacheRepository cacheRepository;

    public Optional<PuntosInfo> obtenerPuntosDesdeCache(String cedula, String placa) {
        return cacheRepository.findPuntos(cedula, placa);
    }

    public void guardarPuntos(PuntosInfo info) {
        cacheRepository.savePuntos(info);
    }
}
