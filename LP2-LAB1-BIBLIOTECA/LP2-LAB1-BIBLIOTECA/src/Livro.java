public class Livro {
    private String titulo;
    private String autor;
    private Integer ano;

    private Boolean disponibilidade;
    private Integer diasEmprestimo;
    private Integer renovacoes;

    public Livro(String titulo, String autor, Integer ano, Boolean disponibilidade, Integer diasEmprestimo, Integer renovacoes) {
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.disponibilidade = disponibilidade;
        this.diasEmprestimo = diasEmprestimo;
        this.renovacoes = renovacoes;
    }

    public String getTitulo() {
        return titulo;
    }
    public String getAutor() {
        return autor;
    }
    public Integer getAno() {
        return ano;
    }
    public Boolean getDisponibilidade() {
        return disponibilidade;
    }
    public void setDisponibilidade(Boolean disponibilidade) {
        this.disponibilidade = disponibilidade;
    }
    public Integer getDiasEmprestimo() {
        return diasEmprestimo;
    }
    public void setDiasEmprestimo(Integer diasEmprestimo) {
        this.diasEmprestimo = diasEmprestimo;
    }
    public Integer getRenovacoes() {
        return renovacoes;
    }
    public void setRenovacoes(Integer renovacoes) {
        this.renovacoes = renovacoes;
    }
}
