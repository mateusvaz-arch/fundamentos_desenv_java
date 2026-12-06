// Ex. 5
package br.edu.infnet.teste;

import br.edu.infnet.web.DestinoInvalidoException;
import br.edu.infnet.web.Devolucao;
import br.edu.infnet.web.Endereco;
import br.edu.infnet.web.PedidoExpresso;
import br.edu.infnet.web.PedidoPadrao;
import br.edu.infnet.web.Rastreavel;

import java.util.ArrayList;
import java.util.List;

public class Ex5RastreavelTeste {

    public static void main(String[] args) throws DestinoInvalidoException {
        System.out.println("===== EX. 5 - INTERFACE RASTREAVEL E COLEÇÃO HETEROGÊNEA =====");

        PedidoPadrao padrao = new PedidoPadrao("PAD5001", 7.5, new Endereco("Rua Central, 15", "Brasília"));
        padrao.registrarEventoRastreamento("Em trânsito para o centro de distribuição");

        PedidoExpresso expresso = new PedidoExpresso("EXP5002", 2.0, new Endereco("Av. Beira Mar, 90", "Fortaleza"), 18.0);
        expresso.registrarEventoRastreamento("Saiu para entrega expressa");

        Devolucao devolucao = new Devolucao("DEV5003", "PAD5001", "Produto com avaria na embalagem");
        devolucao.registrarEventoRastreamento("Coleta reversa agendada com a transportadora");

        List<Rastreavel> itensRastreaveis = new ArrayList<>();
        itensRastreaveis.add(padrao);
        itensRastreaveis.add(expresso);
        itensRastreaveis.add(devolucao);

        for (Rastreavel item : itensRastreaveis) {
            System.out.println(item.statusAtual());
        }
    }
}
