// Ex. 8
package br.edu.infnet.web;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.List;

public class GravadorResumoPedidos {

    public static void gravarResumo(List<Pedido> pedidos, String caminhoArquivo) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(caminhoArquivo))) {
            for (Pedido pedido : pedidos) {
                writer.write(pedido.obterResumo());
                writer.newLine();
            }
        }
    }

    public static void gravarResumoComFalhaSimulada(List<Pedido> pedidos, String caminhoArquivo) {
        try (WriterMonitorado writer = new WriterMonitorado(new FileWriter(caminhoArquivo))) {
            System.out.println("Arquivo aberto com sucesso: " + caminhoArquivo);

            for (int i = 0; i < pedidos.size(); i++) {
                Pedido pedido = pedidos.get(i);
                writer.write(pedido.obterResumo());
                writer.newLine();
                System.out.println("Linha " + (i + 1) + " gravada com sucesso.");

                if (i == 0) {
                    throw new IOException("Falha simulada de disco durante a escrita após a abertura do arquivo.");
                }
            }
        } catch (IOException e) {
            System.err.println("Erro capturado durante a escrita: " + e.getMessage());
            System.out.println("Explicação: Como o recurso foi declarado no cabeçalho do try-with-resources e implementa "
                    + "AutoCloseable, a JVM invoca close() automaticamente ao sair do bloco try, mesmo quando uma "
                    + "exceção é lançada no meio da escrita, antes de executar o bloco catch.");
        }
    }

    private static class WriterMonitorado extends BufferedWriter {

        public WriterMonitorado(Writer out) {
            super(out);
        }

        @Override
        public void close() throws IOException {
            super.close();
            System.out.println("[try-with-resources] Método close() chamado automaticamente: recurso fechado com segurança.");
        }
    }
}
