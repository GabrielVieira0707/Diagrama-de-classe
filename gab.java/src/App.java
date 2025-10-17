public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
    }
}

import domain.Aluno;
import domain.Avaliacao;
import domain.Curso;
import domain.Disciplina;
import domain.Pessoa;
import domain.Professor;
import domain.Turma;

public class App {
    public static void main(String[] args) throws Exception {
        
        Professor professor = new Professor("Carlos Eduardo", "Uberlandia", "34 90907653", "Doutorado", "DS");
        Curso curso = new Curso(01, "cursinho", professor);
        Pessoa pessoa = new Pessoa("Ric", "Logo ali", "34 997182340");
        Aluno aluno = new Aluno("rafa", "aqui", "34 9878978978", "18192021", "cursando", curso);
        Avaliacao avaliacao = new Avaliacao(10, 11, 15, "75%", aluno, null);
        Turma turma = new Turma(2025, 1, "Sexta-Feira", "07:30 - 09:10", professor);
        Disciplina disciplina = new Disciplina(010, "Analise de Sistemas", "100Horas", "Diagrama de Classe", "ChatGPT", turma, curso);

        
        
        
        
        System.out.println(curso);
        System.out.println(pessoa);
        System.out.println(aluno);
        System.out.println(professor);
        System.out.println(avaliacao);
        System.out.println(turma);
        System.out.println(disciplina);

    }
}