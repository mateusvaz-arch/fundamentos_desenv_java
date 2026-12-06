// Ex. 8
package br.edu.infnet.teste;

import br.edu.infnet.web.DestinoInvalidoException;
import br.edu.infnet.web.Endereco;
import br.edu.infnet.web.GravadorResumoPedidos;
import br.edu.infnet.web.Pedido;
import br.edu.infnet.web.PedidoExpresso;
import br.edu.infnet.web.PedidoPadrao;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Ex8GravacaoArquivoTeste {

    public static void main(String[] args) throws DestinoInvalidoException {
        System.out.println("===== EX. 8 - GRAVAÇÃO DE RESUMO COM TRY-WITH-RESOURCES =====");

        List<Pedido> pedidosProcessados = List.of(
                new PedidoPadrao("PAD8001", 10.0, new Endereco("Av. Paulista, 1000", "São Paulo")),
                new PedidoExpresso("EXP8002", 4.0, new Endereco("Rua Lameira, 99", "Barcarena"), 28.0),
                new PedidoPadrao("PAD8003", 7.5, new Endereco("Av. Atlântica, 400", "Rio de Janeiro"))
        );

        String arquivoResumo = "resumo_pedidos.txt";
        System.out.println("\n--- Parte 1: Gravação bem-sucedida ---");
        try {
            GravadorResumoPedidos.gravarResumo(pedidosProcessados, arquivoResumo);
            System.out.println("Resumo gravado com sucesso em: " + Path.of(arquivoResumo).toAbsolutePath());
            System.out.println("Conteúdo gravado:");
            for (String linha : Files.readAllLines(Path.of(arquivoResumo))) {
                System.out.println("  " + linha);
            }
        } catch (IOException e) {
            System.err.println("Erro ao gravar arquivo de resumo: " + e.getMessage());
        }

        System.out.println("\n--- Parte 2: Falha intencional durante a escrita após abertura do recurso ---");
        String arquivoFalha = "resumo_pedidos_falha.txt";
        GravadorResumoPedidos.gravarResumoComFalhaSimulada(pedidosProcessados, arquivoFalha);
    }
}
