package model;

public class Administrador extends Pessoa {

    public Administrador() {
        super();
    }

    public Administrador(String nome, String email) {
        super(nome, email);
    }

    @Override
    public String getTipo() {
        return "Administrador";
    }
}