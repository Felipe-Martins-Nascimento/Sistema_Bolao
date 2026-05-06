package model;

import java.util.ArrayList;
import java.util.Comparator;

public class Grupo {

    private String nome;
    private Campeonato campeonato;

    private ArrayList<Participante> participantes = new ArrayList<>();
    private ArrayList<Aposta> apostas = new ArrayList<>();

    public Grupo() {}

    public Grupo(String nome, Campeonato campeonato) {
        this.nome = nome;
        this.campeonato = campeonato;
    }

    public String getNome() { return nome; }
    public Campeonato getCampeonato() { return campeonato; }

    public ArrayList<Participante> getParticipantes() { return participantes; }
    public ArrayList<Aposta> getApostas() { return apostas; }

    public boolean addParticipante(Participante p) {
        if (p == null) return false;
        if (participantes.size() >= 5) return false;

        for (Participante x : participantes) {
            if (x.getNome().equalsIgnoreCase(p.getNome())) return false;
        }

        participantes.add(p);
        return true;
    }

    public boolean addAposta(Aposta a) {
        if (a == null) return false;

        for (Aposta x : apostas) {
            if (x.getParticipante().equals(a.getParticipante())
                    && x.getPartida().equals(a.getPartida())) {
                return false;
            }
        }

        apostas.add(a);
        return true;
    }

    public void calcularPontuacoes() {

        for (Participante p : participantes) {
            p.setPontos(0);
        }

        for (Aposta a : apostas) {

            if (a.getPartida() != null && a.getPartida().isEncerrada()) {

                Partida p = a.getPartida();

                int pts = a.getParticipante().calcularPontos(
                        p.getGolsCasa(),
                        p.getGolsVisitante(),
                        a.getGolsCasa(),
                        a.getGolsVisitante()
                );

                a.getParticipante().addPontos(pts);
            }
        }
    }

    public ArrayList<Participante> getClassificacao() {

        calcularPontuacoes();

        ArrayList<Participante> rank = new ArrayList<>(participantes);

        rank.sort(Comparator.comparingInt(Participante::getPontos).reversed());

        return rank;
    }
}