// Ex. 7
package br.edu.infnet.teste;

import br.edu.infnet.web.DestinoInvalidoException;
import br.edu.infnet.web.Endereco;
import br.edu.infnet.web.Pedido;
import br.edu.infnet.web.PedidoExpresso;
import br.edu.infnet.web.PedidoPadrao;

public class Ex7ExcecoesTeste {

    public static void main(String[] args) {
        System.out.println("===== EX. 7 - TRATAMENTO DE EXCEÇÕES (PESO E DESTINO) =====");

        // Cenário 1: peso <= 0
        System.out.println("\n--- Tentativa 1: Peso inválido (-5.0 kg) ---");
        try {
            Pedido pedidoPesoInvalido = new PedidoPadrao("ERR7001", -5.0, new Endereco("Rua A, 10", "São Paulo"));
            pedidoPesoInvalido.impressao();
        } catch (IllegalArgumentException e) {
            System.err.println("[Erro de Peso] " + e.getMessage());
        } catch (DestinoInvalidoException e) {
            System.err.println("[Erro de Destino] " + e.getMessage());
        } finally {
            System.out.println("Tentativa de criação do pedido concluída (com sucesso ou não).");
        }

        // Cenário 2: cidade de destino não atendida
        System.out.println("\n--- Tentativa 2: Cidade não atendida (Tóquio) ---");
        try {
            Pedido pedidoDestinoInvalido = new PedidoExpresso("ERR7002", 8.0, new Endereco("Av. Shibuya, 50", "Tóquio"), 30.0);
            pedidoDestinoInvalido.impressao();
        } catch (IllegalArgumentException e) {
            System.err.println("[Erro de Peso] " + e.getMessage());
        } catch (DestinoInvalidoException e) {
            System.err.println("[Erro de Destino] " + e.getMessage());
        } finally {
            System.out.println("Tentativa de criação do pedido concluída (com sucesso ou não).");
        }

        // Cenário 3: pedido válido
        System.out.println("\n--- Tentativa 3: Pedido válido ---");
        try {
            Pedido pedidoValido = new PedidoExpresso("OKP7003", 6.5, new Endereco("Rua do Comércio, 75", "Recife"), 25.0);
            pedidoValido.impressao();
        } catch (IllegalArgumentException e) {
            System.err.println("[Erro de Peso] " + e.getMessage());
        } catch (DestinoInvalidoException e) {
            System.err.println("[Erro de Destino] " + e.getMessage());
        } finally {
            System.out.println("Tentativa de criação do pedido concluída (com sucesso ou não).");
        }
    }
}
