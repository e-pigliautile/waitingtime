package com.example;

public class Main {
    public static void main(String[] args) {

        Utente u1 = new Utente(1, "Mario", "Rossi", "mario@email.it", true);
        Utente u2 = new Utente(2, "Luisa", "Bianchi", "luisa@email.it", true);

        Palestra palestra = new Palestra(
                1,
                "Green Theory",
                "Viale Ernia 1",
                "Magione"
        );

        palestra.addUtente(u1);
        palestra.addUtente(u2);

        FileManager.salvaPalestra(palestra, "palestra.json");
    }
}