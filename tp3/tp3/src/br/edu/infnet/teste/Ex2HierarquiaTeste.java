// Ex. 2
package br.edu.infnet.teste;

import br.edu.infnet.web.DestinoInvalidoException;
import br.edu.infnet.web.Endereco;
import br.edu.infnet.web.Pedido;
import br.edu.infnet.web.PedidoExpresso;
import br.edu.infnet.web.PedidoPadrao;

public class Ex2HierarquiaTeste {

    public static void main(String[] args) throws DestinoInvalidoException {
        System.out.println("===== EX. 2 - CLASSE ABSTRATA PEDIDO E SUBCLASSES =====");

        // Tentativa de instanciar Pedido diretamente (comentada porque não compila):
        // Pedido pedidoGenerico = new Pedido("GEN0001", 5.0);
        // Erro gerado pelo compilador Java (javac):
        // "error: Pedido is abstract; cannot be instantiated"
        // Isso garante no negócio que nenhum pedido exista sem tipo de entrega definido (Padrão ou Expresso).

        PedidoPadrao padrao = new PedidoPadrao(
                "PAD2001",
                6.0,
                new Endereco("Rua das Flores, 50", "Porto Alegre")
        );

        PedidoExpresso expresso = new PedidoExpresso(
                "EXP2002",
                6.0,
                new Endereco("Av. Central, 150", "Curitiba"),
                30.0
        );

        padrao.impressao();
        expresso.impressao();
    }
}
