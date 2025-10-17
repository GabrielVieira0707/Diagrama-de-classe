package domain;

public class aluno {
    
}
package domain;

import java.util.List;

public class Aluno extends Pessoa {
    private String matricula;
    private String situacao;
    private Curso curso;
    private List<Avaliacao> avaliacoes;
    
    public Aluno(String nome, String endereco, String telefone, String matricula, String situacao, Curso curso) {
        super(nome, endereco, telefone);
        this.matricula = matricula;
        this.situacao = situacao;
        this.curso = curso;
    }
    public Aluno() {
    }
    public String getMatricula() {
        return matricula;
    }
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    public String getSituacao() {
        return situacao;
    }
    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }
    public Curso getCurso() {
        return curso;
    }
    public void setCurso(Curso curso) {
        this.curso = curso;
    }
    public List<Avaliacao> getAvaliacoes() {
        return avaliacoes;
    }
    public void setAvaliacoes(List<Avaliacao> avaliacoes) {
        this.avaliacoes = avaliacoes;
    }
    public void matricularCurso(){}
    public void trancar(){}
    public void formar(){}
    public void abandonar(){}
    public void obterAvaliacoes(){}
    public void emitirHistoricoEscolar(){}

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Aluno{");
        sb.append("matricula=").append(matricula);
        sb.append(", situacao=").append(situacao);
        sb.append(", curso=").append(curso);
        sb.append(", avaliacoes=").append(avaliacoes);
        sb.append('}');
        return sb.toString();
    }
    
}