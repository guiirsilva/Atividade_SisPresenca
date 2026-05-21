// Essa classe associa um participante à sua presença no evento
public class Presenca {

    private Participante participante;
    private boolean presente;

    // Construtor da classe Presença
    public Presenca(Participante participante, boolean presente) {
        this.participante = participante;
        this.presente = presente;
    }

    public Participante getParticipante() {
        return participante;
    }

    // Retorna o status da presença
    public boolean isPresente() {
        return presente;
    }

    // Método que verifica se o participante está presente e exibe a situação dele
    public void exibirPresenca() {
        if (presente) {
            System.out.println(participante.getNome() + " - Presente");
        } else {
            System.out.println(participante.getNome() + " - Ausente");
        }
    }
}
