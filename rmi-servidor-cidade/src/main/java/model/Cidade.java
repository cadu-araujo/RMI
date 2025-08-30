package model;

import java.io.Serializable;

public class Cidade implements Serializable {

    private String nome;

    private Estado estado;

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Cidade{" +
                "nome='" + nome + '\'' +
                ", estado=" + estado +
                '}';
    }

    public Cidade() {}

    public Cidade(Estado estado, String nome) {
        this.estado = estado;
        this.nome = nome;
    }
}
