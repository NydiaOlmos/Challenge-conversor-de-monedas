package com.naomi.conversiones;

import com.google.gson.Gson;
import com.naomi.configuraciones.ApiConfig;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConversorMoneda {
    private final String url_inicio = "https://v6.exchangerate-api.com/v6/";
    private final HttpClient client = HttpClient.newHttpClient();

    public Conversion conversor (String base, String target, double amount) {
        URI url = URI.create(url_inicio + ApiConfig.getApiKey() + "/pair/"+
                base + "/" + target + "/" + amount);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(url)
                .build();
        try {
            HttpResponse<String> response = null;
            response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            return new Conversion(new Gson().fromJson(response.body(), Moneda.class), amount);
        } catch (Exception e) {
            throw new RuntimeException("Ha habido un error con la conversión. " + e);
        }
    }
    public MonedasCodes listadoCodigos (String code) {
        URI url = URI.create(url_inicio + ApiConfig.getApiKey() + "/latest/" + code);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(url)
                .build();
        try {
            HttpResponse<String> response = null;
            response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            return new Gson().fromJson(response.body(), MonedasCodes.class);
        } catch (Exception e) {
            throw new RuntimeException("No se ha encontrado datos de ese código. " + e);
        }
    }
}
