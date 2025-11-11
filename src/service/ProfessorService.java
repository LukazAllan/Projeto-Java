package service;

import enums.ProfEnum;
import model.Professor;
import java.util.ArrayList;

public class ProfessorService {
    private ArrayList<Professor> professores = new ArrayList<Professor>();

    public ArrayList<Professor> getProfessores() {
        return professores;
    }

    public void addProfessor(Professor professor) {
        this.professores.add(professor);
        System.out.println("Professor " +professor.nome() + " adicionado com sucesso!");
    }

    public void delProfessorByName(String nome) {
        for (Professor p: professores){
            if (p.nome().equalsIgnoreCase(nome)){
                professores.remove(p);
                System.out.println("Professor " +nome + " encontrado e removido com sucesso!");
                return;
            }
        }
        System.out.println("Professor " +nome + " não encontrado.");
    }

    public void delProfessorByIndex(int index) {
        System.out.println("Professor " + professores.get(index).nome() + "removido com sucesso!");
        professores.remove(index);
    }

    public void altProfessorByName(String nome, ProfEnum pe, int i){
        for (Professor p: professores){
            if (p.nome().equalsIgnoreCase(nome)){
                switch (pe){
                    case IDADE -> {
                        p.setIdade(i);
                    }
                    case ID -> {
                        p.setId(i);
                    }
                    default -> {
                        System.out.println("ENUM não encontrado!");
                    }
                }
                return;
            }
        }
        System.out.println("Professor " +nome + " não encontrado.");
    }
    public void altProfessorByName(String nome, ProfEnum pe, String s){
        for (Professor p: professores){
            if (p.nome().equalsIgnoreCase(nome)){
                switch (pe){
                    case NOME -> {
                        p.setNome(s);
                    }
                    case CPF -> {
                        p.setCpf(s);
                    }
                    case ESPECIALIDADE -> {
                        p.setEspecialidade(s);
                    }
                    default -> {
                        System.out.println("ENUM não encontrado!");
                    }
                }
                return;
            }
        }
        System.out.println("Professor " +nome + " não encontrado.");
    }
    public void altProfessorByName(String nome, ProfEnum pe, double d){
        for (Professor p: professores){
            if (p.nome().equalsIgnoreCase(nome)){
                switch (pe){
                    case SALARIO -> {
                        p.setSalario(d);
                    }
                    default -> {
                        System.out.println("ENUM não encontrado!");
                    }
                }
                return;
            }
        }
        System.out.println("Professor " +nome + " não encontrado.");
    }
}
