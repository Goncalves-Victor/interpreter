package org.example;

public class Escola {
    public static String formula = "nota1 + nota2 / 2 + notaTrabalho";

    public static double calcularNota(double nota1, double nota2, double notaTrabalho) {
        String expressao;
        expressao = formula.replace("nota1", Double.toString(nota1));
        expressao = expressao.replace("nota2", Double.toString(nota2));
        expressao = expressao.replace("notaTrabalho", Double.toString(notaTrabalho));
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas(expressao);
        return interpretador.interpretar();
    }
}


