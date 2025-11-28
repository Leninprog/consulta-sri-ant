package com.example.consulta_sri_ant.repository;

import com.example.consulta_sri_ant.model.PuntosInfo;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CacheRepository {

    private final RedisTemplate<String, String> redisTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    private String buildKey(String cedula, String placa) {
        return "puntos:" + cedula + ":" + placa;
    }

    public Optional<PuntosInfo> findPuntos(String cedula, String placa) {
        String key = buildKey(cedula, placa);

        try {
            String json = redisTemplate.opsForValue().get(key);
            if (json == null) {
                return Optional.empty();
            }

            PuntosInfo info = objectMapper.readValue(json, PuntosInfo.class);
            return Optional.of(info);
        } catch (IOException e) {
            e.printStackTrace();
            return Optional.empty();
        } catch (Exception e) {
            // Si no hay Redis o falla la conexión, nos comportamos como si no hubiera nada en cache
            System.out.println("No se pudo leer desde Redis, devolviendo cache vacío: " + e.getMessage());
            return Optional.empty();
        }
    }

    public void savePuntos(PuntosInfo info) {
        String key = buildKey(info.getCedula(), info.getPlaca());
        try {
            String json = objectMapper.writeValueAsString(info);
            redisTemplate.opsForValue().set(key, json);
            // Si quieres TTL:
            // redisTemplate.expire(key, Duration.ofMinutes(10));
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        } catch (Exception e) {
            // Si no hay Redis, simplemente no guardamos en cache
            System.out.println("No se pudo guardar en Redis, se continúa sin cache: " + e.getMessage());
        }
    }
}
