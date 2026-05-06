package model;

import java.time.LocalDateTime;

public class Partida {

    private Clube casa;
    private Clube visitante;
    private LocalDateTime dataHora;

    private int golsCasa;
    private int golsVisitante;

    private boolean encerrada;

    public Partida() {
        this.encerrada = false;
    }

    public Partida(Clube casa, Clube visitante, LocalDateTime dataHora) {
        this.casa = casa;
        this.visitante = visitante;
        this.dataHora = dataHora;
        this.encerrada = false;
    }

    public Clube getCasa() { return casa; }
    public Clube getVisitante() { return visitante; }

    public LocalDateTime getDataHora() { return dataHora; }

    public int getGolsCasa() { return golsCasa; }
    public int getGolsVisitante() { return golsVisitante; }

    public boolean isEncerrada() { return encerrada; }

    public void registrarResultado(int gc, int gv) {
        this.golsCasa = gc;
        this.golsVisitante = gv;
        this.encerrada = true;
    }

    public boolean podeApostar() {
        return !encerrada && LocalDateTime.now().isBefore(dataHora.minusMinutes(20));
    }

    @Override
    public String toString() {
        return casa + " x " + visitante;
    }
}