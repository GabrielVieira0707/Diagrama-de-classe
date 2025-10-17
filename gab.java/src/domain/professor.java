package domain;

public class professor {
    
}
package domain;

public class Professor extends Pessoa {
    private String titulacaoMaxima;
    private String curso;
    
    

    public Professor(String nome, String endereco, String telefone, String titulacaoMaxima, String curso) {
        super(nome, endereco, telefone);
        this.titulacaoMaxima = titulacaoMaxima;
        this.curso = curso;
    }
    public Professor() {
    }
    public String getTitulacaoMaxima() {
        return titulacaoMaxima;
    }

    public void setTitulacaoMaxima(String titulacaoMaxima) {
        this.titulacaoMaxima = titulacaoMaxima;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Professor{");
        sb.append("titulacaoMaxima=").append(titulacaoMaxima);
        sb.append(", curso=").append(curso);
        sb.append('}');
        return sb.toString();
    }

}