// Ex. 1
package br.edu.infnet.teste;

import br.edu.infnet.web.DestinoInvalidoException;
import br.edu.infnet.web.Endereco;
import br.edu.infnet.web.Pedido;
import br.edu.infnet.web.PedidoExpresso;

public class Ex1PedidoExpressoTeste {

    public static void main(String[] args) throws DestinoInvalidoException {
        System.out.println("===== EX. 1 - PEDIDO EXPRESSO =====");

        PedidoExpresso expresso1 = new PedidoExpresso(
                "EXP1001",
                4.0,
                new Endereco("Av. Paulista, 1000", "São Paulo"),
                25.0
        );

        PedidoExpresso expresso2 = new PedidoExpresso(
                "EXP1002",
                10.5,
                new Endereco("Rua Lameira, 99", "Barcarena"),
                40.0
        );

        System.out.printf("Regra de cálculo: (peso * R$%.2f/kg) + taxa de urgência%n%n", Pedido.VALOR_POR_QUILO);

        expresso1.impressao();
        System.out.printf(" -> Pedido %s | Peso: %.2f kg | Taxa Urgência: R$%.2f | Custo Total: R$%.2f%n%n",
                expresso1.getCodigo(), expresso1.getPeso(), expresso1.getTaxaUrgencia(), expresso1.calcularCustoTotal());

        expresso2.impressao();
        System.out.printf(" -> Pedido %s | Peso: %.2f kg | Taxa Urgência: R$%.2f | Custo Total: R$%.2f%n",
                expresso2.getCodigo(), expresso2.getPeso(), expresso2.getTaxaUrgencia(), expresso2.calcularCustoTotal());
    }
}
