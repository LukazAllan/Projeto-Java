package model;

import model.interfaces.Folha;

public final class Professor extends Pessoa implements Folha {
    private int id;
    private String especialidade;
    private double salario;


    public Professor(String nome, int idade, String cpf, int id, String especialidade, double salario) {
        super(nome, idade, cpf);
        this.id = id;
        this.especialidade = especialidade;
        this.salario = salario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    public void calcSalario() {
        System.out.println("Salario calculado");
    }

    @Override
    public String toString() {
        return "Professor{" +
                "id=" + id +
                ", especialidade='" + especialidade + '\'' +
                ", salario=" + salario +
                ", nome='" + nome + '\'' +
                ", idade=" + idade +
                ", cpf='" + cpf + '\'' +
                '}';
    }
}
