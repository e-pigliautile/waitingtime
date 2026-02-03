package com.example;

import java.util.ArrayList;

public class Palestra {
    private int id;
    private String nome;
    private String indirizzo;
    private String citta;

    private ArrayList<Utente> utenti = new ArrayList<>();

    public Palestra(int id, String nome, String indirizzo, String citta) {
        this.id = id;
        this.nome = nome;
        this.indirizzo = indirizzo;
        this.citta = citta;
        utenti = new ArrayList<>();
    }

    public void addUtente(Utente utente) {
        utenti.add(utente);
    }
}