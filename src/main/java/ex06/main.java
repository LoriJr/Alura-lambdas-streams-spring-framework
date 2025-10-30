package ex06;

import ex06.models.Assinatura;
import ex06.models.Produto;
import ex06.models.Servico;
import ex06.servicos.Avaliacao;

public class main {
    public static void main(String[] args) {

        Produto monitor = new Produto("123", "Monitor");
        Servico instalaco = new Servico("123", "Instalação");
        Assinatura assinatura = new Assinatura("123", "Ultra HD");

        Avaliacao<Produto> avaliaMonitor = new Avaliacao<>(
                monitor, 9, "Muito bom");
        Avaliacao<Servico> avaliaInstalacao = new Avaliacao<>(
                instalaco, 10, "Muito bom");
        Avaliacao<Assinatura> avaliaAssinatura = new Avaliacao<>(
                assinatura, 5, "Não gostei muito");

        System.out.println(avaliaMonitor);
        System.out.println(avaliaInstalacao);
        System.out.println(avaliaAssinatura);

    }

}
