// Essa classe representa o evento onde será feito o controle de presença
public class Evento {

    private String nomeEvento;
    private String data;

    // Construtor da classe Evento
    public Evento(String nomeEvento, String data) {
        this.nomeEvento = nomeEvento;
        this.data = data;
    }

    public String getNomeEvento() {
        return nomeEvento;
    }

    public String getData() {
        return data;
    }

    // Método que exibe os dados do evento
    public void exibirEvento() {
        System.out.println("Evento: " + nomeEvento);
        System.out.println("Data: " + data);
    }
}
