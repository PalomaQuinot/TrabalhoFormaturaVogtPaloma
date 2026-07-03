package controller;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Conversores {
    public static double conversorDinheiro(String valor) {
        double valorDouble;
        Pattern regexDouble = Pattern.compile("^\\d+(\\.?\\d+)?$");
        Pattern regexVirgula = Pattern.compile("^\\d+(,\\d+)?$");
        Matcher matcherDouble = regexDouble.matcher(valor);
        Matcher matcherVirgula = regexVirgula.matcher(valor);
        if (matcherDouble.matches() || matcherVirgula.matches()) {
            if (matcherVirgula.matches()) {
                valorDouble=Double.parseDouble(valor.replace(",", "."));
            } else {
                valorDouble=Double.parseDouble(valor);
            }
            if (valorDouble>=0) {
                return valorDouble;
            } else return -2.0;
        } else return -1.0;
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
}
