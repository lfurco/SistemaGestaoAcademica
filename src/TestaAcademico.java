public class TestaAcademico{

    public static void main(String[] args){

        // Alunos = Independentes
        Aluno a1 = new Aluno (1, "Lucas", 123, "CC");
        Aluno a2 = new Aluno (2, "Bianca", 23, "ADS");

        // Criando Disciplina
        Disciplina d1 = new Disciplina();

        // Agregar os alunos na Disciplina
        d1.matricularAluno(a1);
        d1.matricularAluno(a2);

        // Composição =  Criar avaliação dentro da Disciplina
        d1.criarAvaliacao(1, "Prova Semestral");

        // Adiciona questoes dentro da avaliacao, pegando a PRIMERIA avaliacao
        Avaliacao av = d1.getAvaliacoes().get(0);   // O get(0) pra ser o primeiro da lista

        // Composição Aninhada = 3 Questões usando Metodo Específico
        av.adicionarQuestao(1, "O que é POO?", 2.0f);   // 2.0f = Nota para cada Questão
        av.adicionarQuestao(2, "Explique Encapsulamento", 3.0f);
        av.adicionarQuestao(3, "Explique Herança", 5.0f);

        // Mostrar a Estrutura
        System.out.println(d1.toString());

    }
}