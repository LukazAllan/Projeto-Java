package model;

import model.interfaces.Folha;

public class Coordenador extends Pessoa implements Folha {
    private int id;
    private double salario;


    public Coordenador(String nome, int idade, String cpf, int id, double salario) {
        super(nome, idade, cpf);
        this.id = id;
        this.salario = salario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
                ", salario=" + salario + '\'' +
                ", nome='" + nome +
                ", idade=" + idade + '\'' +
                ", cpf='" + cpf + '\'' +
                '}';
    }
}
