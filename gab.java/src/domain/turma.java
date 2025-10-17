package domain;

public class turma {
    
}
package domain;

import java.util.List;

public class Turma {
    private Integer ano;
    private Integer semestre;
    private String diasSemana;
    private String horarios;
    private Professor professor;
    private List<Disciplina> disciplinas;
    private List<Avaliacao> avaliacoes;
    
    public Turma() {
    }
    
    public Turma(Integer ano, Integer semestre, String diasSemana, String horarios, Professor professor) {
        this.ano = ano;
        this.semestre = semestre;
        this.diasSemana = diasSemana;
        this.horarios = horarios;
        this.professor = professor;
    }

    public Integer getAno() {
        return ano;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }

    public Integer getSemestre() {
        return semestre;
    }

    public void setSemestre(Integer semestre) {
        this.semestre = semestre;
    }

    public String getDiasSemana() {
        return diasSemana;
    }

    public void setDiasSemana(String diasSemana) {
        this.diasSemana = diasSemana;
    }

    public String getHorarios() {
        return horarios;
    }

    public void setHorarios(String horarios) {
        this.horarios = horarios;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public List<Avaliacao> getAvaliacoes() {
        return avaliacoes;
    }

    public void setAvaliacoes(List<Avaliacao> avaliacoes) {
        this.avaliacoes = avaliacoes;
    }

    public List<Disciplina> getDisciplinas() {
        return disciplinas;
    }

    public void setDisciplinas(List<Disciplina> disciplinas) {
        this.disciplinas = disciplinas;
    }
    
    public void abrirTurma(){}
    public void alocarProfessor(){}
    public void matricularAluno(){}
    public void emitirDiario(){}

    @Override
    public String toString() {
        return "Turma [ano=" + ano + ", semestre=" + semestre + ", diasSemana=" + diasSemana + ", horarios=" + horarios
                + ", professor=" + professor + ", disciplinas=" + disciplinas + ", avaliacoes=" + avaliacoes + "]";
    }

    

}