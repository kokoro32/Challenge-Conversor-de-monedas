package com.aluracursos.challenge1.calculos;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import com.aluracursos.challenge1.service.ConsumoAPI;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class Conversion {

    public double convertirMonedas(String monedaBase, String monedaAConvertir){
        ConsumoAPI consumoAPI = new ConsumoAPI();
        String apiKey =  System.getenv("EXCHANGE_API_KEY");
        String urlBase = "https://v6.exchangerate-api.com/v6/"+ apiKey+ "/pair/"+monedaBase+"/"+monedaAConvertir;
        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();
        var json = consumoAPI.obtenerDatosConversion(urlBase);
        JsonObject objetoJson = JsonParser.parseString(json).getAsJsonObject();

        return objetoJson.get("conversion_rate").getAsDouble();
    }
}
