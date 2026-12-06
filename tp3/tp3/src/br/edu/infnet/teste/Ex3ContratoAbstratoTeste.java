// Ex. 3
package br.edu.infnet.teste;

import br.edu.infnet.web.DestinoInvalidoException;
import br.edu.infnet.web.Endereco;
import br.edu.infnet.web.Pedido;
import br.edu.infnet.web.PedidoExpresso;
import br.edu.infnet.web.PedidoPadrao;

public class Ex3ContratoAbstratoTeste {

    public static void main(String[] args) throws DestinoInvalidoException {
        System.out.println("===== EX. 3 - MÉTODO ABSTRATO calcularCustoTotal() =====");

        Pedido padrao = new PedidoPadrao("PAD3001", 8.0, new Endereco("Rua A, 10", "Salvador"));
        Pedido expresso = new PedidoExpresso("EXP3002", 8.0, new Endereco("Rua B, 20", "Recife"), 35.0);

        System.out.printf("PedidoPadrao (%s): R$%.2f%n", padrao.getCodigo(), padrao.calcularCustoTotal());
        System.out.printf("PedidoExpresso (%s): R$%.2f%n", expresso.getCodigo(), expresso.calcularCustoTotal());
    }
}
