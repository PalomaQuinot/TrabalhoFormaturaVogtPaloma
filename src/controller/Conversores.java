package controller;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Conversores {
    
    public static void main(String[] args) {
        System.out.println(conversorTelefone("(11) 98765-4321"));
    }
    
    /*
        Verifica se a String contém um double positivo e retorna o valor certinho. Funciona com '.' e ','.
        Entrada: valor(String).
        Saída: double contendo o valor da string, double contendo -1.0 caso a String valor não siga os padrões (valor inválido),
        double contendo -2.0 caso a String valor tenha um número negativo.
     */
    public static double conversorDinheiro(String valor) {

        double valorDouble; //Declara variável que retornará o valor em double ao final do processo

        //Define os padrões de validação da String valor
        Pattern regexDouble = Pattern.compile("^\\d+(\\.?\\d+)?$"); //Regex com padrão numérico usando '.'
        Pattern regexVirgula = Pattern.compile("^\\d+(,\\d+)?$"); //Regex com padrão numérico usando ','
        Matcher matcherDouble = regexDouble.matcher(valor);
        Matcher matcherVirgula = regexVirgula.matcher(valor);

        //Verifica se a String valor segue algum dos padrões declarados acima, se não, não é um valor válido
        if (matcherDouble.matches() || matcherVirgula.matches()) {
            //Verifica se a String valor segue o padrão com vírgula
            if (matcherVirgula.matches()) {
                valorDouble=Double.parseDouble(valor.replace(",", ".")); //Substitui a vírgula por um ponto final e converte a String valor para double
            } else {
                valorDouble=Double.parseDouble(valor); //Converte a String valor para double
            }

            //Verifica se o valor(double) é positivo ou nulo
            if (valorDouble>=0) {
                return valorDouble; //Se for um número positivo ou nulo, retorna o valor(double)
            } else return -2.0; //Se não for um número negativo retornará -2.0
        } else return -1.0; //Se não for um valor válido retornará -1.0
    }
    /*  
        Formata um número double com até quatro casas decimais. 
        Entrada: valor (double), número de casas decimais (int) 
        Saída: String formatada.
    */
    public static String formatarDouble(double valor, int casas){

        // Define os símbolos com ponto para milhar e vírgula para decimal
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols();
        simbolos.setDecimalSeparator(',');
        simbolos.setGroupingSeparator('.');

        DecimalFormat formatoFracao;

        switch(casas) {
            case 1:
                formatoFracao = new DecimalFormat("#,##0.0", simbolos);
                break;
            case 2:
                formatoFracao = new DecimalFormat("#,##0.00", simbolos);
                break;
            case 3:
                formatoFracao = new DecimalFormat("#,##0.000", simbolos);
                break;
            case 4:
                formatoFracao = new DecimalFormat("#,##0.0000", simbolos);
                break;
            default:
                formatoFracao = new DecimalFormat("#,##0.####", simbolos); // fallback com até 4 casas decimais
        }

        return formatoFracao.format(valor);
    }
    
    
    /*
        Regex utilizado: ^(?:\(\d{2}\)|\d{2}) ?(?:9\d{4}|\d{4})-?\d{4}$
   
        Entrada:
            Celulares (9 dígitos):
                Formatação completa: (11) 98765-4321
                Parênteses e espaço (sem traço): (11) 987654321
                Parênteses e traço (sem espaço): (11)98765-4321
                Apenas parênteses: (11)987654321
                Espaço e traço (sem parênteses): 11 98765-4321
                Apenas espaço: 11 987654321
                Apenas traço: 1198765-4321
                Apenas números (sem formatação): 11987654321

            Telefones Fixos (8 dígitos):
                Formatação completa: (11) 8765-4321
                Parênteses e espaço (sem traço): (11) 87654321
                Parênteses e traço (sem espaço): (11)8765-4321
                Apenas parênteses: (11)87654321
                Espaço e traço (sem parênteses): 11 8765-4321
                Apenas espaço: 11 87654321
                Apenas traço: 118765-4321
                Apenas números (sem formatação): 1187654321
   
        Saída: Apenas espaço: 11 987654321
    */
    public static String conversorTelefone(String telefone) {
        String telefoneFormatado;
       
        telefoneFormatado = telefone.replaceAll("\\(|\\)|-| ", "");
       
        StringBuilder sb = new StringBuilder(telefoneFormatado);
        sb.insert(2, " ");;
       
        telefoneFormatado = sb.toString();
        return telefoneFormatado;
    }
    
    public static String conversorCPF(String cpf) {
        String cpfFormatado;
        
        cpfFormatado = cpf.replaceAll("\\.|-| ", "");
        
        return cpfFormatado;
    }
}
