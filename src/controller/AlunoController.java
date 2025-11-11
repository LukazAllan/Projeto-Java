package controller;

import enums.AlunEnum;
import model.Aluno;
import service.AlunoService;

import java.util.ArrayList;

public class AlunoController {
    private final AlunoService PS = new AlunoService();

    public void addAluno(Aluno aluno) {
        PS.addAluno(aluno);
    }
    public ArrayList<Aluno> getAlunoes() {
        return PS.getAlunos();
    }
    public void altAlunoByName(String nome, AlunEnum pe, String mod) {
        PS.altAlunoByName(nome, pe, mod);
    }
    public void altAlunoByName(String nome, AlunEnum pe, int mod) {
        PS.altAlunoByName(nome, pe, mod);
    }
    public void altAlunoByName(String nome, AlunEnum pe, double mod) {
        PS.altAlunoByName(nome, pe, mod);
    }
    public void delAlunoByName(String nome) {
        PS.delAlunoByName(nome);
    }
}
