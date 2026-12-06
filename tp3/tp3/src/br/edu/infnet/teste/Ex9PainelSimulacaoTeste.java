// Ex. 9
package br.edu.infnet.teste;

import br.edu.infnet.web.PainelSimulacao;

public class Ex9PainelSimulacaoTeste {

    public static void main(String[] args) {
        System.out.println("===== EX. 9 - PAINEL DE SIMULAÇÃO SEMANAL =====");

        // Array unidimensional de tamanho 7: total de pedidos processados por dia (Segunda a Domingo)
        int[] totalPorDia = {40, 55, 48, 62, 75, 50, 30};

        // Array bidimensional [7][2]: coluna 0 = Pedido Padrão, coluna 1 = Pedido Expresso
        int[][] pedidosPorTipo = {
                {28, 12}, // Segunda  -> 28 + 12 = 40
                {35, 20}, // Terça    -> 35 + 20 = 55
                {30, 18}, // Quarta   -> 30 + 18 = 48
                {40, 22}, // Quinta   -> 40 + 22 = 62
                {45, 30}, // Sexta    -> 45 + 30 = 75
                {32, 18}, // Sábado   -> 32 + 18 = 50
                {20, 10}  // Domingo  -> 20 + 10 = 30
        };

        System.out.println("\n--- Cenário 1: Dados consistentes ---");
        PainelSimulacao.exibirEVerificarPainel(totalPorDia, pedidosPorTipo);

        System.out.println("\n--- Cenário 2: Teste com valor intencionalmente inconsistente (Quinta-feira) ---");
        int[][] pedidosComInconsistencia = {
                {28, 12},
                {35, 20},
                {30, 18},
                {40, 27}, // Quinta intencionalmente alterada: 40 + 27 = 67 (esperado: 62)
                {45, 30},
                {32, 18},
                {20, 10}
        };
        PainelSimulacao.exibirEVerificarPainel(totalPorDia, pedidosComInconsistencia);
    }
}
