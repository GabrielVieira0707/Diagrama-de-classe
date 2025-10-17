package domain;

public class curso {
    
}
package domain;
import java.util.*;
public class Curso {
    private Integer codigo;
    private String descricao;
    private Professor coordenador;
    private List<Aluno> alunos;
    private List<Professor> professores;
    
    public Curso(Integer codigo, String descricao, Professor coordenador) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.coordenador = coordenador;
    }
    public Curso() {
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
    public Professor getCoordenador() {
        return coordenador;
    }
    public void setCoordenador(Professor coordenador) {
        this.coordenador = coordenador;
    }
    public List<Aluno> getAlunos() {
        return alunos;
    }
    public void setAlunos(List<Aluno> alunos) {
        this.alunos = alunos;
    }
    public List<Professor> getProfessores() {
        return professores;
    }
    public void setProfessores(List<Professor> professores) {
        this.professores = professores;
    }
    public void cadastrar(){}

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Curso{");
        sb.append("codigo=").append(codigo);
        sb.append(", descricao=").append(descricao);
        sb.append(", coordenador=").append(coordenador);
        sb.append(", alunos=").append(alunos);
        sb.append(", professores=").append(professores);
        sb.append('}');
        return sb.toString();
    }

}