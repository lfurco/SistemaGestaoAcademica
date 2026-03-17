import java.util.ArrayList;

public class Disciplina {

    private int id;
    private String nome;
    private String professor;
    // Arrays
    private ArrayList<Aluno> alunos;
    private ArrayList<Avaliacao> avaliacoes;

    // Construtor Vazio
    public Disciplina() {
        // Criamos as listas para armazenar alunos e avaliações
        this.alunos = new ArrayList<>();
        this.avaliacoes = new ArrayList<>();
    }

    public void matricularAluno(Aluno a){
        alunos.add(a);  // Apenas adiciona dentro da lista
    }

    public void criarAvaliacao(int id, String nome){
        Avaliacao av = new Avaliacao(); // Criando uma avaliação dentro da disciplina

        // av.setId(id);
        // av.setNome(nome);         Caso fosse usar

        avaliacoes.add(av); // Adiciona na lista de avaliacoes
    }




    // Para fazer a Composicao Aninhada
    public ArrayList<Avaliacao> getAvaliacoes(){
        return avaliacoes;
    }


    // toString pra testar
    @Override
    public String toString() {
        return "Disciplina{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", professor='" + professor + '\'' +
                ", alunos=" + alunos +
                ", avaliacoes=" + avaliacoes +
                '}';
    }

}

