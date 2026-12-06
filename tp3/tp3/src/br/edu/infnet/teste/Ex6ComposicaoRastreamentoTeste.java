// Ex. 6
package br.edu.infnet.teste;

import br.edu.infnet.web.DestinoInvalidoException;
import br.edu.infnet.web.Devolucao;
import br.edu.infnet.web.Endereco;
import br.edu.infnet.web.PedidoExpresso;
import br.edu.infnet.web.PedidoPadrao;
import br.edu.infnet.web.Rastreavel;

import java.util.List;

public class Ex6ComposicaoRastreamentoTeste {

    public static void main(String[] args) throws DestinoInvalidoException {
        System.out.println("===== EX. 6 - COMPOSIÇÃO COM HISTORICORASTREAMENTO =====");

        PedidoPadrao padrao = new PedidoPadrao("PAD6001", 9.0, new Endereco("Rua das Palmeiras, 10", "Rio de Janeiro"));
        padrao.registrarEventoRastreamento("Separado no estoque");
        padrao.registrarEventoRastreamento("Postado na transportadora");
        padrao.registrarEventoRastreamento("Em rota de entrega");

        PedidoExpresso expresso = new PedidoExpresso("EXP6002", 4.5, new Endereco("Av. Central, 300", "São Paulo"), 22.0);
        expresso.registrarEventoRastreamento("Despachado via carga aérea");
        expresso.registrarEventoRastreamento("Entregue ao destinatário");

        Devolucao devolucao = new Devolucao("DEV6003", "EXP6002", "Tamanho incorreto");
        devolucao.registrarEventoRastreamento("Coletado no endereço do cliente");
        devolucao.registrarEventoRastreamento("Recebido no centro de triagem");

        System.out.println("--- Histórico completo de cada objeto ---");
        System.out.println("PedidoPadrao   : " + padrao.getHistoricoRastreamento());
        System.out.println("PedidoExpresso : " + expresso.getHistoricoRastreamento());
        System.out.println("Devolucao      : " + devolucao.getHistoricoRastreamento());

        System.out.println("\n--- Status atual delegado via interface Rastreavel ---");
        List<Rastreavel> rastreaveis = List.of(padrao, expresso, devolucao);
        for (Rastreavel r : rastreaveis) {
            System.out.println(r.statusAtual());
        }
    }
}
