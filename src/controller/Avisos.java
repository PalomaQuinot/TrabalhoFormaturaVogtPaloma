package controller;

import javax.swing.JOptionPane;

public class Avisos {
    public static void avisoDataInvalida() {
        JOptionPane.showMessageDialog(null, "Preencha com uma data válida", "Data Inválida", 0);
    }
    public static void avisoDescricaoCaracteres() {
        JOptionPane.showMessageDialog(null, "Descrição deve conter no mín 1 e no máx 300 caracteres", "Número de Caracteres Inválidos na Descrição", 0);
    }
    public static void avisoNomeEventoCaracteres() {
        JOptionPane.showMessageDialog(null, "Use no mín 1 e no máx 50 caracteres no Nome do Evento", "Número de Caracteres Inválidos no Nome do Evento", 0);
    }
    public static void avisoValorNegativo() {
        JOptionPane.showMessageDialog(null,"O valor deve ser positivo", "Valor Inválido", 0);
    }
    public static void avisoValorInvalido() {
        JOptionPane.showMessageDialog(null,"O valor deve ser numérico", "Valor Inválido", 0);
    }
    public static void confirmarExclusao() {
        JOptionPane.showConfirmDialog(null, "Deseja confirmar a exclusão do evento?", "Confirmação", 0);
    }
}
