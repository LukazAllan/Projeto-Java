package model;

public final class Aluno extends Pessoa {
    private String matricula;
    private double nota1, nota2, nota3;

    public Aluno(String nome, int idade, String cpf, String matricula, double nota1, double nota2, double nota3) {
        super(nome, idade, cpf);
        this.matricula = matricula;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    public double getNota3() {
        return nota3;
    }

    public void setNota3(double nota3) {
        this.nota3 = nota3;
    }

    public double getMedia(){
        return (this.nota1 +this.nota2 +this.nota3)/3;
    }
}
