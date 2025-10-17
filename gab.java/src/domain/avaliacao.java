package domain;

public class avaliacao {
    
}
package domain;

public class Avaliacao {
    public Integer nota1;
    public Integer nota2;
    public Integer notaProvaFinal;
    public String frequencia;
    public Aluno aluno;
    public Turma turma;
    public Avaliacao(Integer nota1, Integer nota2, Integer notaProvaFinal, String frequencia, Aluno aluno,
            Turma turma) {
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.notaProvaFinal = notaProvaFinal;
        this.frequencia = frequencia;
        this.aluno = aluno;
        this.turma = turma;
    }
    public Avaliacao() {
    }
    public Integer getNota1() {
        return nota1;
    }
    public void setNota1(Integer nota1) {
        this.nota1 = nota1;
    }
    public Integer getNota2() {
        return nota2;
    }
    public void setNota2(Integer nota2) {
        this.nota2 = nota2;
    }
    public Integer getNotaProvaFinal() {
        return notaProvaFinal;
    }
    public void setNotaProvaFinal(Integer notaProvaFinal) {
        this.notaProvaFinal = notaProvaFinal;
    }
    public String getFrequencia() {
        return frequencia;
    }
    public void setFrequencia(String frequencia) {
        this.frequencia = frequencia;
    }
    public Aluno getAluno() {
        return aluno;
    }
    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }
    public Turma getTurma() {
        return turma;
    }
    public void setTurma(Turma turma) {
        this.turma = turma;
    }
    public void lancarAvaliacao(){}
    public void calcularAprovacao(){}

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Avaliacao{");
        sb.append("nota1=").append(nota1);
        sb.append(", nota2=").append(nota2);
        sb.append(", notaProvaFinal=").append(notaProvaFinal);
        sb.append(", frequencia=").append(frequencia);
        sb.append(", aluno=").append(aluno);
        sb.append(", turma=").append(turma);
        sb.append('}');
        return sb.toString();
    }
    
}