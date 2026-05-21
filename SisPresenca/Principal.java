// Essa é a classe principal, responsável por executar a aplicação
public class Principal {

    public static void main(String[] args) {

        // Criação do evento
        Evento evento = new Evento("Semana de Oração", "14/05/2026");

        // Mostra os dados do evento
        evento.exibirEvento();

        // Esse bloco faz a criação dos participantes
        Participante p1 = new Participante("Mayara", 18, 1);
        Participante p2 = new Participante("Larissa", 20, 2);
        Participante p3 = new Participante("Guilherme", 17, 3);

        // Esse bloco faz o registro das presenças
        Presenca pr1 = new Presenca(p1, true);
        Presenca pr2 = new Presenca(p2, false);
        Presenca pr3 = new Presenca(p3, true);

        // Criação do gerenciador
        GerenciadorPresenca gerenciador = new GerenciadorPresenca();

        // Esse bloco adiciona as presenças na lista
        gerenciador.registrarPresenca(pr1);
        gerenciador.registrarPresenca(pr2);
        gerenciador.registrarPresenca(pr3);

        // Criação do relatório
        Relatorio relatorio = new Relatorio();

        // Geração do relatório final
        relatorio.gerarRelatorio(gerenciador);
    }
}
