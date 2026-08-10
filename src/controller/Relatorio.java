package controller;

import java.awt.Desktop;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;

public class Relatorio {

    public static void gerarRelatorio(String nome, String responsavel, String data, String descricao, String investido, String arrecadado,
            String lucro, String porcentagem, int id) {
        
        String relatorio = "";
        
        relatorio = relatorio + "Nome Evento = " + nome
                + "\nID = " + id
                + "\nResponsável = " + responsavel
                + "\nData = " + data
                + "\nDescrição = " + descricao
                + "\nInvestido = R$" + investido
                + "\nArrecadado = R$" + arrecadado
                + "\nLucro = R$" + lucro
                + "\nPorcentagem Meta = " + porcentagem + "%\n\n";

        gerarArquivo(relatorio);
    }

    public static void gerarArquivo(String relatorio) {
        String nomeUsuario = System.getProperty("user.name");
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("C:\\Users\\" + nomeUsuario + "\\Desktop\\arquivo.txt", false));) {
            bw.write(relatorio);

            Desktop.getDesktop().open(new File("C:\\Users\\" + nomeUsuario + "\\Desktop\\arquivo.txt"));
        } catch (Exception e) {
            System.out.println("erro" + e);
        }
    }
}
