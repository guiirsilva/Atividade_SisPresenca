// Essa classe representa as pessoas cadastradas no sistema
public class Participante {

    private String nome;
    private int idade;
    private int id;

    // Construtor que é executado quando criamos um objeto Participante
    public Participante(String nome, int idade, int id) {
        this.nome = nome;
        this.idade = idade;
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public int getId() {
        return id;
    }

    // Método que exibe os dados do participante
    public void exibirDados() {
        System.out.println("ID: " + id);
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
    }
}
