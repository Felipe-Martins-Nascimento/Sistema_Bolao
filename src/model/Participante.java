package model;

public class Participante extends Pessoa implements Pontuavel {

    private int pontos;

    public Participante() {
        super();
        this.pontos = 0;
    }

    public Participante(String nome, String email) {
        super(nome, email);
        this.pontos = 0;
    }

    public int getPontos() {
        return pontos;
    }

    public void setPontos(int pontos) {
        this.pontos = pontos;
    }

    public void addPontos(int pts) {
        this.pontos += pts;
    }

    @Override
    public int calcularPontos(int gcReal, int gvReal, int gcAposta, int gvAposta) {

        if (gcReal == gcAposta && gvReal == gvAposta) {
            return 10;
        }

        int real = Integer.compare(gcReal, gvReal);
        int aposta = Integer.compare(gcAposta, gvAposta);

        return real == aposta ? 5 : 0;
    }

    @Override
    public String getTipo() {
        return "Participante";
    }

    @Override
public String toString() {
    return getNome();
}
}