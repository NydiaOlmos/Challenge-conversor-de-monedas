package com.naomi.conversiones;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class GeneradorJson {
    private final String path;
    private final ArrayList<String> codeMonedasList;
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public GeneradorJson(String path) {
        this.path = path;
        codeMonedasList = new ArrayList<>();
    }

    public void guardarArchivoMonedas (String code) throws IOException {
        ConversorMoneda conversorMoneda = new ConversorMoneda();
        MonedasCodes monedasCodes = conversorMoneda.listadoCodigos(code);

        FileWriter escritura = new FileWriter(path);
        escritura.write(gson.toJson(monedasCodes.conversion_rates()));
        escritura.close();
    }

    public void guardarHistorial (String historial) throws IOException {
        FileWriter escritura = new FileWriter(path);
        escritura.write(gson.toJson(historial));
        escritura.close();
    }

    public ArrayList<String> listaCodigos () throws IOException {
        FileReader lectura = new FileReader(path);
        int data = lectura.read();
        while (data != -1){
            data = lectura.read();
            char caracter = (char) data;
            if (caracter == '"') {
                StringBuilder key = new StringBuilder();
                String keyS = "";
                for (int i = 0; i < 3; i++) {
                    caracter = (char) lectura.read();
                    if (Character.isLetter(caracter)) {
                        key.append(caracter);
                        keyS = key.toString();
                    }
                }
                if (!keyS.isEmpty()){
                    codeMonedasList.add(keyS);
                }
            }
        }
        lectura.close();
        return codeMonedasList;
    }
}
