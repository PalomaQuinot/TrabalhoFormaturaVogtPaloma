/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author paloma
 */
public class Estudante {
    private String nome, cpf, turma, email, telefone;

    public Estudante(String nome, String cpf, String turma, String email, String telefone) {
        this.nome = nome;
        this.cpf = cpf;
        this.turma = turma;
        this.email = email;
        this.telefone = telefone;
    }

    public String getNome() {
        return nome;
    }
    

    @Override
    public String toString() {
        return "Estudante{" + "nome=" + nome + ", cpf=" + cpf + ", turma=" + turma + ", email=" + email + ", telefone=" + telefone + '}';
    }
    
}
