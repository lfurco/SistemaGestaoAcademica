import java.util.ArrayList;

public class Avaliacao {

    // Atributos
    private int id;
    private String nome;
    // Lista que vai armazenar todas as questões da avaliação
    private ArrayList<Questao> questoes;

    // Construtor Vazio
    public Avaliacao() {
        // Aqui estamos criando o ArrayList que vai guardar as questões
        this.questoes = new ArrayList<>();
    }

    // Método de Composição
    public void adicionarQuestao(int num, String texto, float peso) {

        // Criamos um novo objeto Questao usando os dados recebidos
        Questao q = new Questao(num, texto, peso);

        // Adicionamos essa questão dentro da lista de questões da avaliação
        // Ou seja, a avaliação passa a "ter" essa questão
        questoes.add(q);
    }


    // toString pra testar
    @Override
    public String toString() {
        return "Avaliacao{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", questoes=" + questoes +
                '}';
    }

}