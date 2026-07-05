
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


    public Evento(String nome, String descricao, Estudante estudante, int id, double investido, double arrecadado) {
        this.nome = nome;
        this.descricao = descricao;
        this.investido = investido;
        this.arrecadado = arrecadado;
        this.estudante = estudante;
        this.id=id;
    }
    
    @Override
    public String toString() {
        return "Evento{" + "nome=" + nome + ", descricao=" + descricao + ", investido=" + investido + ", arrecadado=" + arrecadado + ", estudante=" + estudante.getNome() + '}';
    }
}
