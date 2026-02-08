package com.example.demo.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsumoAPI {

    public String obtenerDatos(String url) {
        // 1. Creamos el cliente que enviará la petición
        HttpClient client = HttpClient.newHttpClient();

        // 2. Construimos la petición con la dirección (URL) de la API
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = null;

        try {
            // 3. Enviamos la petición y recibimos la respuesta como texto
            response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e) {
            // Si algo sale mal (sin internet, URL caída), lanzamos un error
            throw new RuntimeException("Error al conectar con la API: " + e.getMessage());
        }

        // 4. Devolvemos el cuerpo de la respuesta (el JSON)
        return response.body();
    }
}