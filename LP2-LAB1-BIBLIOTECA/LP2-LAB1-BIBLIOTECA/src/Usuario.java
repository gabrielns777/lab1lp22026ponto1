import java.util.ArrayList;

public class Usuario {
    private String username;
    private String senha;
    public ArrayList<Livro> emprestimos = new ArrayList<>();


    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getSenha() {
        return senha;
    }
    public void setSenha(String senha) {
        this.senha = senha;
    }
}
