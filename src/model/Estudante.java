
package model;

/**
 *
 * @author paloma
 */
public class Estudante implements Comparable<Estudante>{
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
    public String getCpf(){
        return cpf;
    }
    public String getTelefone(){
        return telefone;
    }
    public String getTurma(){
        return turma;
    }
    public String getEmail(){
        return email;
    }
    

    @Override
    public String toString() {
        return "Estudante{" + "nome=" + nome + ", cpf=" + cpf + ", turma=" + turma + ", email=" + email + ", telefone=" + telefone + '}';
    }

    @Override
    public int compareTo(Estudante outro) {
        return this.nome.compareTo(outro.nome);
    }
    
}
