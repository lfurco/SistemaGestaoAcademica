public class Aluno{

    // Atributos
    private int id;
    private String nome;
    private int ra;
    private String curso;

    // Construtor Vazio
    public Aluno() {

    }

    // Construtor

    public Aluno(int id, String nome, int ra, String curso) {
        this.id = id;
        this.nome = nome;
        this.ra = ra;
        this.curso = curso;
    }

    // GETTERS
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getRa() {
        return ra;
    }

    public String getCurso() {
        return curso;
    }

    // SETTERS
    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setRa(int ra) {
        this.ra = ra;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    // toString
    @Override
    public String toString() {
        return "Aluno{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", ra=" + ra +
                ", curso='" + curso + '\'' +
                '}';
    }
}

