// Ex. 9
package br.edu.infnet.web;

public class PainelSimulacao {

    private static final String[] DIAS_SEMANA = {
            "Segunda", "Terça", "Quarta", "Quinta", "Sexta", "Sábado", "Domingo"
    };

    public static boolean exibirEVerificarPainel(int[] totalPorDia, int[][] pedidosPorTipo) {
        if (totalPorDia.length != 7 || pedidosPorTipo.length != 7) {
            throw new IllegalArgumentException("Os arrays devem conter exatamente 7 posições (um por dia da semana).");
        }

        boolean tudoConsistente = true;

        System.out.printf("%-10s | %-8s | %-8s | %-10s | %-14s | %s%n",
                "Dia", "Padrão", "Expresso", "Soma Tipos", "Total Esperado", "Status");
        System.out.println("----------------------------------------------------------------------------------");

        for (int i = 0; i < pedidosPorTipo.length; i++) {
            int padrao = pedidosPorTipo[i][0];
            int expresso = pedidosPorTipo[i][1];
            int somaColunas = padrao + expresso;
            int totalEsperado = totalPorDia[i];

            String status;
            if (somaColunas == totalEsperado) {
                status = "OK";
            } else {
                status = "INCONSISTENTE (diferença de " + (somaColunas - totalEsperado) + ")";
                tudoConsistente = false;
            }

            System.out.printf("%-10s | %8d | %8d | %10d | %14d | %s%n",
                    DIAS_SEMANA[i], padrao, expresso, somaColunas, totalEsperado, status);
        }

        if (tudoConsistente) {
            System.out.println("Resultado da verificação: todos os dias estão consistentes.");
        } else {
            System.out.println("Resultado da verificação: foram detectadas inconsistências nos totais diários!");
        }

        return tudoConsistente;
    }
}
