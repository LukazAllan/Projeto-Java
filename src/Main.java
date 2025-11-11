import model.Aluno;
import model.Professor;
import service.AlunoService;
import service.ProfessorService;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        ProfessorService PS = new ProfessorService();

        for (Professor p:
                Arrays.asList(
                        new Professor("Allan", 23, "123.456.789-10",1112, "Ciencia da computação", 3500.91),
                        new Professor("Charlie Brown", 23, "123.456.789-10",1112, "Ciencia da computação", 3500.91),
                        new Professor("Carlos Silva", 45, "123.456.789-00",1001, "Matemática", 4500.00),
                        new Professor("Ana Santos", 38, "987.654.321-00",1002, "Física", 4200.00),
                        new Professor("Roberto Alves", 42, "456.789.123-00",1003, "Química", 4300.00),
                        new Professor("Maria Oliveira", 35, "789.123.456-00",1004, "Biologia", 4100.00),
                        new Professor("João Pereira", 50, "321.654.987-00",1005, "História", 3800.00),
                        new Professor("Fernanda Costa", 39, "654.987.321-00",1006, "Geografia", 3700.00),
                        new Professor("Paulo Mendes", 47, "159.753.486-00",1007, "Português", 4000.00),
                        new Professor("Juliana Ramos", 33, "753.159.486-00",1008, "Inglês", 3900.00),
                        new Professor("Ricardo Souza", 41, "486.159.753-00",1009, "Educação Física", 3600.00),
                        new Professor("Beatriz Lima", 36, "258.369.147-00",1010, "Artes", 3500.00),
                        new Professor("Sérgio Cardoso", 48, "369.147.258-00",1011, "Filosofia", 3750.00),
                        new Professor("Camila Torres", 34, "147.258.369-00",1012, "Sociologia", 3700.00),
                        new Professor("Marcos Andrade", 32, "852.741.963-00",1013, "Informática", 4800.00),
                        new Professor("Patrícia Nunes", 44, "741.963.852-00",1014, "Economia", 4600.00),
                        new Professor("Eduardo Martins", 51, "963.852.741-00",1015, "Direito", 5200.00)
                )
        ){
            PS.addProfessor(p);
        }
        ArrayList<Professor> P = new ArrayList<>();

        AlunoService AS = new AlunoService();

        for (Aluno a:
                Arrays.asList(
                        new Aluno("Lucas Oliveira", 20, "111.222.333-44", "2023001", 8.5, 7.8, 9.2),
                        new Aluno("Mariana Costa", 21, "222.333.444-55", "2023002", 9.8, 9.5, 9.9),
                        new Aluno("Pedro Santos", 22, "333.444.555-66", "2023003", 7.2, 8.0, 7.5),
                        new Aluno("Ana Rodrigues", 19, "444.555.666-77", "2023004", 8.0, 8.5, 7.8),
                        new Aluno("Bruno Silva", 23, "555.666.777-88", "2023005", 9.5, 9.0, 9.7),
                        new Aluno("Carla Mendes", 20, "666.777.888-99", "2023006", 8.8, 9.2, 8.5),
                        new Aluno("Diego Almeida", 21, "777.888.999-00", "2023007", 7.5, 8.2, 7.8),
                        new Aluno("Fernanda Lima", 22, "888.999.000-11", "2023008", 9.0, 8.7, 9.3),
                        new Aluno("Gabriel Souza", 19, "999.000.111-22", "2023009", 8.2, 7.5, 8.8),
                        new Aluno("Isabela Torres", 20, "000.111.222-33", "2023010", 7.8, 8.4, 7.9),
                        new Aluno("Rafael Pereira", 21, "111.222.333-44", "2023011", 6.5, 7.0, 8.2),
                        new Aluno("Laura Martins", 22, "222.333.444-55", "2023012", 9.2, 9.6, 9.4),
                        new Aluno("Thiago Rocha", 19, "333.444.555-66", "2023013", 8.7, 8.9, 8.5),
                        new Aluno("Patrícia Nunes", 20, "444.555.666-77", "2023014", 9.1, 8.8, 9.0),
                        new Aluno("Vinícius Cardoso", 21, "555.666.777-88", "2023015", 8.4, 8.1, 8.7)
                )){
            AS.addAluno(a);
        }


        System.out.println(PS.getProfessores());
        System.out.println(AS.getAlunos());
    }
}