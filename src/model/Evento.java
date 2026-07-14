
package model;

import view.Principal;

import java.time.LocalDate;

/**
 *
 * @author paloma
 */
public class Evento {
    private String nome, descricao;
    private double investido, arrecadado;
    private Estudante estudante;
    private int id;
    private LocalDate data;


    public Evento(String nome, String descricao, Estudante estudante, int id, double investido, double arrecadado, LocalDate data) {
        this.nome = nome;
        this.descricao = descricao;
        this.investido = investido;
        this.arrecadado = arrecadado;
        this.estudante = estudante;
        this.id = id;
        this.data = data;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getInvestido() {
        return investido;
    }

    public double getArrecadado() {
        return arrecadado;
    }

    public Estudante getEstudante() {
        return estudante;
    }

    public int getId() {
        return id;
    }

    public LocalDate getData() {
        return data;
    }

    @Override
    public String toString() {
        return "Evento{" + "nome=" + nome + ", descricao=" + descricao + ", investido=" + investido + ", arrecadado=" + arrecadado + ", estudante=" + estudante.getNome() + '}';
    }

}
