// Ex. 4
package br.edu.infnet.teste;

import br.edu.infnet.web.DestinoInvalidoException;
import br.edu.infnet.web.Endereco;
import br.edu.infnet.web.Pedido;
import br.edu.infnet.web.PedidoExpresso;
import br.edu.infnet.web.PedidoPadrao;

import java.util.ArrayList;
import java.util.List;

public class Ex4PolimorfismoTeste {

    public static void main(String[] args) throws DestinoInvalidoException {
        System.out.println("===== EX. 4 - DESPACHO POLIMÓRFICO =====");

        List<Pedido> pedidos = new ArrayList<>();
        pedidos.add(new PedidoPadrao("PAD4001", 5.0, new Endereco("Av. Atlântica, 200", "Rio de Janeiro")));
        pedidos.add(new PedidoExpresso("EXP4002", 5.0, new Endereco("Av. Paulista, 500", "São Paulo"), 20.0));
        pedidos.add(new PedidoPadrao("PAD4003", 12.0, new Endereco("Rua da Bahia, 30", "Belo Horizonte")));
        pedidos.add(new PedidoExpresso("EXP4004", 3.0, new Endereco("Rua XV de Novembro, 80", "Curitiba"), 15.0));

        double somaTotal = 0.0;

        for (Pedido pedido : pedidos) {
            double custo = pedido.calcularCustoTotal();
            somaTotal += custo;
            pedido.impressao();
        }

        System.out.printf("%nCusto total acumulado de todos os pedidos: R$%.2f%n", somaTotal);
        System.out.println("Explicação: Embora todas as referências na lista sejam do tipo Pedido, a JVM realiza "
                + "ligação dinâmica em tempo de execução (polimorfismo) e invoca automaticamente o método "
                + "calcularCustoTotal() sobrescrito na classe concreta de cada objeto (PedidoPadrao ou PedidoExpresso).");
    }
}
