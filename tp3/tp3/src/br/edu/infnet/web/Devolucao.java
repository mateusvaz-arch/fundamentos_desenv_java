// Ex. 5, 6
package br.edu.infnet.web;

public class Devolucao implements Rastreavel {

    private final String codigoDevolucao;
    private final String codigoPedidoOriginal;
    private final String motivo;
    private final HistoricoRastreamento historicoRastreamento;

    public Devolucao(String codigoDevolucao, String codigoPedidoOriginal, String motivo) {
        this.codigoDevolucao = codigoDevolucao;
        this.codigoPedidoOriginal = codigoPedidoOriginal;
        this.motivo = motivo;
        this.historicoRastreamento = new HistoricoRastreamento("Devolução solicitada (" + motivo + ")");
    }

    public String getCodigoDevolucao() {
        return codigoDevolucao;
    }

    public String getCodigoPedidoOriginal() {
        return codigoPedidoOriginal;
    }

    public String getMotivo() {
        return motivo;
    }

    public void registrarEventoRastreamento(String descricao) {
        historicoRastreamento.registrarEvento(descricao);
    }

    public HistoricoRastreamento getHistoricoRastreamento() {
        return historicoRastreamento;
    }

    @Override
    public String statusAtual() {
        return "[Devolucao " + codigoDevolucao + " ref. " + codigoPedidoOriginal + "] "
                + historicoRastreamento.obterStatusAtual();
    }
}
