/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author paloma
 */
public class Evento {
    private String nome, descricao;
    private double investido, arrecadado;
    private Estudante estudante;
    private int id;


    public Evento(String nome, String descricao, double investido, Estudante estudante, int id) {
        this.nome = nome;
        this.descricao = descricao;
        this.investido = investido;
        this.estudante = estudante;
        this.id=id;
    }
    
    @Override
    public String toString() {
        return "Evento{" + "nome=" + nome + ", descricao=" + descricao + ", investido=" + investido + ", arrecadado=" + arrecadado + ", estudante=" + estudante.getNome() + '}';
    }
}
