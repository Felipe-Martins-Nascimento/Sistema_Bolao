package model;

import java.util.ArrayList;

public class Campeonato {

    private String nome;
    private ArrayList<Clube> clubes = new ArrayList<>();
    private ArrayList<Partida> partidas = new ArrayList<>();

    public Campeonato() {
        this.nome = "";
    }

    public Campeonato(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public ArrayList<Clube> getClubes() {
        return clubes;
    }

    public ArrayList<Partida> getPartidas() {
        return partidas;
    }

    public boolean addClube(Clube c) {
        if (c == null) return false;
        if (clubes.size() >= 8) return false;
        if (clubes.contains(c)) return false;
        clubes.add(c);
        return true;
    }

    public void addPartida(Partida p) {
        if (p != null) partidas.add(p);
    }

    @Override
    public String toString() {
        return nome;
    }
}