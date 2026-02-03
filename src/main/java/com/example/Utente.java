package com.example;

public class Utente {
    private int id;
    private String nome;
    private String cognome;
    private String email;
    private boolean abbonamentoAttivo;

    public Utente(int id, String nome, String cognome, String email, boolean abbonamentoAttivo) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
        this.abbonamentoAttivo = abbonamentoAttivo;
    }
}