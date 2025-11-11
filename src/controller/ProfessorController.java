package controller;

import enums.ProfEnum;
import model.Professor;
import service.ProfessorService;

import java.util.ArrayList;

public class ProfessorController {
    private final ProfessorService PS = new ProfessorService();

    public void addProfessor(Professor professor) {
        PS.addProfessor(professor);
    }
    public ArrayList<Professor> getProfessores() {
        return PS.getProfessores();
    }
    public void altProfessorByName(String nome, ProfEnum pe, String mod) {
        PS.altProfessorByName(nome, pe, mod);
    }
    public void altProfessorByName(String nome, ProfEnum pe, int mod) {
        PS.altProfessorByName(nome, pe, mod);
    }
    public void altProfessorByName(String nome, ProfEnum pe, double mod) {
        PS.altProfessorByName(nome, pe, mod);
    }
    public void delProfessorByName(String nome) {
        PS.delProfessorByName(nome);
    }
}