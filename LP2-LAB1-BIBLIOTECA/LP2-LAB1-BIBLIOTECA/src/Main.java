import java.util.Objects;
import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        Usuario usuario = new Usuario();

        Livro novoA = new Livro("Livro A", "A. Adams", 1965, true, 0, 0);
        Livro novoB = new Livro("Livro B", "B. Bento", 1966, true, 0, 0);
        Livro novoC = new Livro("Livro C", "C. Cruz", 1967, true, 0, 0);
        Livro novoD = new Livro("Livro D", "D. Diaz", 1968, true, 0, 0);
        Livro novoE = new Livro("Livro E", "E. Elias", 1969, true, 0, 0);
        Livro novoF = new Livro("Livro F", "F. Fernandes", 1969, true, 0, 0);
        Livro novoG = new Livro("Livro G", "G. Gama", 1970, true, 0, 0);
        Livro novoH = new Livro("Livro H", "H. Hill", 1971, true, 0, 0);
        Livro novoI = new Livro("Livro I", "I. Ignacio", 1972, true, 0, 0);
        Livro novoJ = new Livro("Livro J", "J. James", 1973, true, 0, 0);
        biblioteca.acervo.add(novoA);
        biblioteca.acervo.add(novoB);
        biblioteca.acervo.add(novoC);
        biblioteca.acervo.add(novoD);
        biblioteca.acervo.add(novoE);
        biblioteca.acervo.add(novoF);
        biblioteca.acervo.add(novoG);
        biblioteca.acervo.add(novoH);
        biblioteca.acervo.add(novoI);
        biblioteca.acervo.add(novoJ);

        System.out.println("Biblioteca Lorem Ipsum");
        int act;
        int act2;
        int sucesso;
        int login;

        do {
            System.out.println("1: Entrar na biblioteca");
            System.out.println("2: Criar conta");
            System.out.println("0: Sair");
            act = scan.nextInt();

            switch (act) {
                case 1:
                    System.out.println("Entrando no sistema...");
                    System.out.print("Nome de usuario: ");
                    String user = scan.next();
                    System.out.print("Senha: ");
                    String senha = scan.next();
                    login = login(biblioteca, user, senha);
                    if (login == 1) {
                        usuario.setUsername(user);
                        usuario.setSenha(senha);
                        System.out.println("Login bem-sucedido.");
                        act = 0;
                    }
                    break;
                case 2:
                    System.out.println("Criando nova conta...");
                    System.out.print("Novo nome de usuario: ");
                    String newUser = scan.next();
                    System.out.print("Nova senha: ");
                    String newSenha = scan.next();
                    sucesso = criarConta(biblioteca, newUser, newSenha);
                    if (sucesso == 1) {
                        System.out.println("Conta criada com sucesso.");
                    }
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Tente novamente.");
                    break;
            }
        } while (act != 0);

        do {
            System.out.println("1: Checar acervo");
            System.out.println("2: Fazer emprestimo");
            System.out.println("3: Ler livros emprestados");
            System.out.println("4: Checar meus livros");
            System.out.println("0: Sair");
            act2 = scan.nextInt();
            switch (act2) {
                case 1:
                    System.out.println("Lista de livros");
                    for (int i = 0; i < biblioteca.acervo.size(); i++) {
                        Livro livro = biblioteca.acervo.get(i);
                        System.out.printf(" - %s (%s, %d). Disponivel: %b", livro.getTitulo(), livro.getAutor(), livro.getAno(), livro.getDisponibilidade());
                        System.out.print("\n");
                    }
                    break;
                case 2:
                    System.out.println("Buscando emprestimo...");
                    System.out.print("Nome do livro: ");
                    scan.nextLine();
                    String nomeLivro = scan.nextLine();
                    sucesso = emprestimoLivro(biblioteca, usuario, nomeLivro);
                    if (sucesso == 0) {
                        System.out.println("Livro indisponivel.");
                    }
                    else if (sucesso == 1) {
                        System.out.println("Emprestimo bem-sucedido.");
                    }
                    break;
                case 3:
                    System.out.println("Lendo livros emprestados...");
                    System.out.print("Dias de leitura: ");
                    int diasLeitura = scan.nextInt();
                    lerLivro(usuario, diasLeitura, scan);
                    break;
                case 4:
                    for (int i = 0; i < usuario.emprestimos.size(); i++) {
                        Livro livro = usuario.emprestimos.get(i);
                        System.out.println("Livros na minha estante: ");
                        System.out.printf(" - %s (%s, %d). %d dias emprestado, %d renovacoes.", livro.getTitulo(), livro.getAutor(), livro.getAno(), livro.getDiasEmprestimo(), livro.getRenovacoes());
                        System.out.print("\n");
                    }
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Tente novamente.");
                    break;
            }
        } while (act2 != 0);
    }

    public static int criarConta(Biblioteca biblioteca, String username, String senha) {
        Usuario novo = new Usuario();
        novo.setUsername(username);
        novo.setSenha(senha);

        for (int i = 0; i < biblioteca.usuarios.size(); i++) {
            Usuario teste = biblioteca.usuarios.get(i);
            if (Objects.equals(novo.getUsername(), teste.getUsername())) {
                System.out.println("Nome de usuario ja existe.");
                return 0;
            }
        }
        biblioteca.usuarios.add(novo);
        return 1;
    }

    public static int login(Biblioteca biblioteca, String username, String senha) {
        Usuario novo = new Usuario();
        novo.setUsername(username);
        novo.setSenha(senha);

        for (int i = 0; i < biblioteca.usuarios.size(); i++) {
            Usuario teste = biblioteca.usuarios.get(i);
            if (Objects.equals(novo.getUsername(), teste.getUsername()) && Objects.equals(novo.getSenha(), teste.getSenha())) {
                return 1;
            }
        }
        System.out.println("Conta nao foi encontrada.");
        return 0;
    }

    public static int emprestimoLivro(Biblioteca biblioteca, Usuario usuario, String nomeLivro) {
        for (int i = 0; i < biblioteca.acervo.size(); i++) {
            Livro livro = biblioteca.acervo.get(i);
            if (Objects.equals(livro.getTitulo(), nomeLivro)) {
                if (livro.getDisponibilidade() == false) {
                    return 0;
                }
                usuario.emprestimos.add(livro);
                livro.setDisponibilidade(false);
                return 1;
            }
            System.out.print("\n");
        }
        return 0;
    }

    public static void lerLivro(Usuario usuario, int diasLeitura, Scanner scan) {

        for (int i = 0; i < usuario.emprestimos.size(); i++) {
            Livro livro = usuario.emprestimos.get(i);
            livro.setDiasEmprestimo(livro.getDiasEmprestimo() + diasLeitura);

            if ((livro.getDiasEmprestimo() + livro.getRenovacoes() * 10) < 30 ) {
                System.out.printf("%s ultrapassou os dias de emprestimo. Digite 1 para renovar e 0 para devolver: ", livro.getTitulo());
                int renova = scan.nextInt();
                if (renova == 1) {
                    while (livro.getDiasEmprestimo() >= 10) {
                        livro.setDiasEmprestimo(livro.getDiasEmprestimo() - 10);
                        livro.setRenovacoes(livro.getRenovacoes() + 1);
                    }
                }
                else {
                    usuario.emprestimos.remove(livro);
                    livro.setRenovacoes(0);
                    livro.setDiasEmprestimo(0);
                    livro.setDisponibilidade(true);
                }
            }
            else if ((livro.getDiasEmprestimo() + livro.getRenovacoes() * 10) >= 30 ) {
                System.out.printf("%s ultrapassou os limites do emprestimo e sera devolvido.\n", livro.getTitulo());
                usuario.emprestimos.remove(livro);
                livro.setRenovacoes(0);
                livro.setDiasEmprestimo(0);
                livro.setDisponibilidade(true);
            }
        }
    }

}
