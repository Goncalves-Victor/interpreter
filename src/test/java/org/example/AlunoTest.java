package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AlunoTest {

    @Test
    void deveCalcularExpressaoComFormula() {
        Aluno aluno = new Aluno();
        aluno.setNota1(2.0);
        aluno.setNota2(5.0);
        aluno.setNotaTrabalho(1.0);

        assertEquals(4.5, aluno.calcularNota(), 0.0001);
    }

    @Test
    void deveSomarTrabalhoDepoisDeCalcularMedia() {
        Aluno aluno = new Aluno();
        aluno.setNota1(6.0);
        aluno.setNota2(8.0);
        aluno.setNotaTrabalho(2.0);

        assertEquals(9.0, aluno.calcularNota(), 0.0001);
    }

    @Test
    void deveCalcularMediaComTrabalhoZero() {
        Aluno aluno = new Aluno();
        aluno.setNota1(6.0);
        aluno.setNota2(8.0);
        aluno.setNotaTrabalho(0.0);

        assertEquals(7.0, aluno.calcularNota(), 0.0001);
    }

    @Test
    void deveCalcularNotasDecimais() {
        Aluno aluno = new Aluno();
        aluno.setNota1(7.5);
        aluno.setNota2(8.0);
        aluno.setNotaTrabalho(1.25);

        assertEquals(9.0, aluno.calcularNota(), 0.0001);
    }

}
