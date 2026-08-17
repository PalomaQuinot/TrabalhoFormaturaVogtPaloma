package controller;

import javax.swing.JOptionPane;

public class Avisos {

    //Avisos Tela Cadastro Evento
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
        JOptionPane.showMessageDialog(null, "O valor deve ser positivo", "Valor Inválido", 0);
    }

    public static void avisoValorInvalido() {
        JOptionPane.showMessageDialog(null, "O valor deve ser numérico", "Valor Inválido", 0);
    }

    //Avisos Tela Cadastro Estudante
    public static void avisoNomeEstudanteCaracteres() {
        JOptionPane.showMessageDialog(null, "Use no mín 1 e no máx 50 caracteres no Nome do Estudante", "Número de Caracteres Inválidos no Nome do Estudante", 0);
    }

    public static void avisoCpfInvalido() {
        JOptionPane.showMessageDialog(null, "Insira um CPF existente", "CPF Inválido", 0);
    }

    public static void avisoEmailInvalido() {
        JOptionPane.showMessageDialog(null, "Insira um endereço de e-mail existente", "E-mail Inválido", 0);
    }

    public static void avisoTelefoneInvalido() {
        JOptionPane.showMessageDialog(null, "Insira um número de telefone exitente ", "Telefone Inválido", 0);
    }

    //Avisos Tela Principal
    public static void avisoNenhumEstudanteCadastrado() {
        JOptionPane.showMessageDialog(null, "Por favor, cadastre um estudante para realizar o cadastro de evento", "Nenhum Estudante Cadastrado", 1);
    }

    public static int confirmarExclusao() {
        int excluir = JOptionPane.showConfirmDialog(null, "Deseja confirmar a exclusão do evento?", "Confirmação", 0);
        return excluir;
    }

    public static void verDetalhes() {
        JOptionPane.showMessageDialog(null, "Por favor, selecione um evento para ver os detalhes");
    }

    public static void editarEvento() {
        JOptionPane.showMessageDialog(null, "Por favor, selecione um evento para editá-lo");
    }

    public static void excluirEvento() {
        JOptionPane.showMessageDialog(null, "Por favor, selecione um evento para excluir");
    }

    public static void estudanteCadastradoSucesso() {
        JOptionPane.showMessageDialog(null, "Estudante cadastrado com sucesso!", "", 1);
    }

    public static void nenhumEventoCadastradoGerarRelatorio() {
        JOptionPane.showMessageDialog(null, "Cadastre um evento para gerar um relatório", "Nenhum evento cadastrado", 1);
    }
}
