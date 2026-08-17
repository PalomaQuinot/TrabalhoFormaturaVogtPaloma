package controller;

import java.awt.Desktop;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import model.Evento;

public class Relatorio {
    public static void gerarArquivo(String relatorio) {
        String nomeUsuario = System.getProperty("user.name");
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("C:\\Users\\" + nomeUsuario + "\\Desktop\\arquivo.docx", false));) {
            bw.write(relatorio);

            Desktop.getDesktop().open(new File("C:\\Users\\" + nomeUsuario + "\\Desktop\\arquivo.docx"));
        } catch (Exception e) {
            System.out.println("erro" + e);
        }
    }
}
