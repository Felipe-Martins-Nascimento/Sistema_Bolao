package model;

public class Aposta {

    private Participante participante;
    private Partida partida;

    private int golsCasa;
    private int golsVisitante;

    public Aposta() {}

    public Aposta(Participante participante, Partida partida, int golsCasa, int golsVisitante) {
        this.participante = participante;
        this.partida = partida;
        this.golsCasa = golsCasa;
        this.golsVisitante = golsVisitante;
    }

    public Participante getParticipante() { return participante; }
    public Partida getPartida() { return partida; }

    public int getGolsCasa() { return golsCasa; }
    public int getGolsVisitante() { return golsVisitante; }
}