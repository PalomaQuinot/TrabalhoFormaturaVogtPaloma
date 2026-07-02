package controller;

import javax.swing.JOptionPane;

public class Avisos {
    public static void avisoDataInvalida() {
        JOptionPane.showMessageDialog(null, "Preencha com uma data válida", "Data Inválida", 0);
    }
    public static void avisoDescricaoCaracteres() {
        JOptionPane.showMessageDialog(null, "Use no máximo 300 caracteres na descrição", "Caracteres Excedidos na Descrição", 0);
    }
}
