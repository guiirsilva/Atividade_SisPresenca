// Essa é a classe responsável pelo gerenciamento das presenças registradas
public class GerenciadorPresenca {

    // Vetor que vai armazenar as presenças e variável que controla quantos itens existem
    private Presenca[] listaPresencas;
    private int quantidade;

    // Construtor da classe, que cria um vetor com espaço pra 100 presenças
    public GerenciadorPresenca() {
        listaPresencas = new Presenca[100];
        quantidade = 0;
    }

    // Esse método faz a adição de presenças no vetor e aumentando a quantidade da variável
    public void registrarPresenca(Presenca presenca) {
        listaPresencas[quantidade] = presenca;
        quantidade++;
    }

    // Método que vai listar as presenças
    public void listarPresencas() {
        System.out.println("Lista de Presenças\n");
        for (int i = 0; i < quantidade; i++) {
            listaPresencas[i].exibirPresenca();
        }
    }

    // Método que verifica as presenças no vetor e faz a contagem de pessoas presentes
    public int totalPresentes() {
        int total = 0;
        for (int i = 0; i < quantidade; i++) {
            if (listaPresencas[i].isPresente()) {
                total++;
            }
        }

        return total;
    }

    // Esse método faz o cálculo da porcentagem de presença do evento
    public double calcularPorcentagemPresenca() { 
        if (quantidade == 0) { 
            return 0; 
        }
        double porcentagem = (double) totalPresentes() / quantidade * 100; 

        return (int) Math.round(porcentagem);
    }
}
