package com.example;

import java.io.FileWriter;
import java.io.IOException;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class FileManager {

    public static void salvaPalestra(Palestra palestra, String nomeFile) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        try (FileWriter writer = new FileWriter(nomeFile)) {
            gson.toJson(palestra, writer);
            System.out.println("File JSON salvato correttamente: " + nomeFile);
        } catch (IOException e) {
            System.err.println(e);
        }
    }
}