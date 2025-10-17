package domain;

public class disciplina {
    
}

package domain;

import java.util.List;

public class Disciplina {
    private Integer codigo;
    private String descricao;
    private String cargaHoraria;
    private String ementa;
    private String bibliografia;
    private Turma turma;
    private Curso curso;
    private List<Disciplina> preRequisitos;
    
    public Disciplina(Integer codigo, String descricao, String cargaHoraria, String ementa, String bibliografia,
            Turma turma, Curso curso) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.cargaHoraria = cargaHoraria;
        this.ementa = ementa;
        this.bibliografia = bibliografia;
        this.turma = turma;
        this.curso = curso;
    }
    public Integer getCodigo() {
        return codigo;
    }
    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }
    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    public String getCargaHoraria() {
        return cargaHoraria;
    }
    public void setCargaHoraria(String cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }
    public String getEmenta() {
        return ementa;
    }
    public void setEmenta(String ementa) {
        this.ementa = ementa;
    }
    public String getBibliografia() {
        return bibliografia;
    }
    public void setBibliografia(String bibliografia) {
        this.bibliografia = bibliografia;
    }
    public Turma getTurma() {
        return turma;
    }
    public void setTurma(Turma turma) {
        this.turma = turma;
    }
    public Curso getCurso() {
        return curso;
    }
    public void setCurso(Curso curso) {
        this.curso = curso;
    }
    public List<Disciplina> getPreRequisitos() {
        return preRequisitos;
    }
    public void setPreRequisitos(List<Disciplina> preRequisitos) {
        this.preRequisitos = preRequisitos;
    }
    public void cadastrar(){}

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Disciplina{");
        sb.append("codigo=").append(codigo);
        sb.append(", descricao=").append(descricao);
        sb.append(", cargaHoraria=").append(cargaHoraria);
        sb.append(", ementa=").append(ementa);
        sb.append(", bibliografia=").append(bibliografia);
        sb.append(", turma=").append(turma);
        sb.append(", curso=").append(curso);
        sb.append(", preRequisitos=").append(preRequisitos);
        sb.append('}');
        return sb.toString();
    }
    
}