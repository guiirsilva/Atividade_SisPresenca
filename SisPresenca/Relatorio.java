// Essa classe é responsável por mostrar o relatório final de presença
public class Relatorio {

    // Método para gerar o relatório, que exibe todas as presenças, o total de pessoas presentes e a porcentagem
    public void gerarRelatorio(GerenciadorPresenca gp) {

        System.out.print("\nRelatório Final -> ");
        gp.listarPresencas();
        System.out.println("Total de pessoas presentes: " + gp.totalPresentes() + " (" + gp.calcularPorcentagemPresenca() + "%)");
    }
}
