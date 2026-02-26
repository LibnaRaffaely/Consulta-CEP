package com.estudos.consultaCEP.service;

import com.google.gson.GsonBuilder;
import org.springframework.stereotype.Service;

import com.estudos.consultaCEP.modules.AddressDTO;
import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class AddressService {

    private Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .create();

    private HttpClient client = HttpClient.newHttpClient();

    private HttpRequest request;

    private HttpResponse<String> response;

    public Object search(String cep) {
        cep = cep.replace("-", "");
        String addressAPI = "https://viacep.com.br/ws/" + cep + "/json/";

        try {
            // Consulta CEP
            request = HttpRequest.newBuilder()
                    .uri(URI.create(addressAPI))
                    .build();

            response = client.send(request, HttpResponse.BodyHandlers.ofString());

            var address = gson.fromJson(response.body(), AddressDTO.class);

            String fullAddress = address.logradouro + ", "
                    + address.localidade + ", "
                    + address.uf;

            // Consulta Lat e Long
            String geoAPI = "https://nominatim.openstreetmap.org/search?q="
                    + fullAddress.replace(" ", "+")
                    + "&format=json&limit=1";

            request = HttpRequest.newBuilder()
                    .uri(URI.create(geoAPI))
                    .header("User-Agent", "consultaCEP-app")
                    .build();

            response = client.send(request, HttpResponse.BodyHandlers.ofString());

            var geoArray = gson.fromJson(response.body(), java.util.List.class);

            if (!geoArray.isEmpty()) {
                var location = (java.util.Map<String, Object>) geoArray.get(0);
                address.latitude = location.get("lat").toString();
                address.longitude = location.get("lon").toString();
            }

            return address;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

}
