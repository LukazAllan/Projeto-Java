package service;

import enums.AlunEnum;
import model.Aluno;

import java.util.ArrayList;

public class AlunoService {

    private ArrayList<Aluno> Alunos = new ArrayList<Aluno>();

    public ArrayList<Aluno> getAlunos() {
        return Alunos;
    }

    public void setAlunos(ArrayList<Aluno> Alunos) {
        this.Alunos = Alunos;
    }

    public void addAluno(Aluno Aluno) {
        this.Alunos.add(Aluno);
        System.out.println("Aluno " +Aluno.nome() + " adicionado com sucesso!");
    }

    public void delAlunoByName(String nome) {
        for (Aluno p: Alunos){
            if (p.nome().equalsIgnoreCase(nome)){
                Alunos.remove(p);
                System.out.println("Aluno " +nome + " encontrado e removido com sucesso!");
                return;
            }
        }
        System.out.println("Aluno " +nome + " não encontrado.");
    }

    public void delAlunoByIndex(int index) {
        System.out.println("Aluno " + Alunos.get(index).nome() + "removido com sucesso!");
        Alunos.remove(index);
    }

    public void altAlunoByName(String nome, AlunEnum pe, int i){
        for (Aluno p: Alunos){
            if (p.nome().equalsIgnoreCase(nome)){
                switch (pe){
                    case IDADE -> {
                        p.setIdade(i);
                    }
                    default -> {
                        System.out.println("ENUM não encontrado!");
                    }
                }
                return;
            }
        }
        System.out.println("Aluno " +nome + " não encontrado.");
    }
    public void altAlunoByName(String nome, AlunEnum pe, String s){
        for (Aluno p: Alunos){
            if (p.nome().equalsIgnoreCase(nome)){
                switch (pe){
                    case NOME -> {
                        p.setNome(s);
                    }
                    case CPF -> {
                        p.setCpf(s);
                    }
                    case MATRICULA -> {
                        p.setMatricula(s);
                    }
                    default -> {
                        System.out.println("ENUM não encontrado!");
                    }
                }
                return;
            }
        }
        System.out.println("Aluno " +nome + " não encontrado.");
    }
    public void altAlunoByName(String nome, AlunEnum pe, double d){
        for (Aluno p: Alunos){
            if (p.nome().equalsIgnoreCase(nome)){
                switch (pe){
                    case NOTA1 -> {
                        p.setNota1(d);
                    }
                    case NOTA2 -> {
                        p.setNota2(d);
                    }
                    case NOTA3 -> {
                        p.setNota3(d);
                    }
                    default -> {
                        System.out.println("ENUM não encontrado!");
                    }
                }
                return;
            }
        }
        System.out.println("Aluno " +nome + " não encontrado.");
    }
}
