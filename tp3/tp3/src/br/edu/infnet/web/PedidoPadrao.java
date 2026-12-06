// Ex. 2, 3, 5, 6, 7
package br.edu.infnet.web;

public class PedidoPadrao extends Pedido implements Rastreavel {

    private final HistoricoRastreamento historicoRastreamento;

    public PedidoPadrao(String codigo, double peso, Endereco endereco, Prioridade prioridade) throws DestinoInvalidoException {
        super(codigo, peso, endereco, prioridade);
        this.historicoRastreamento = new HistoricoRastreamento("Pedido padrão registrado");
    }

    public PedidoPadrao(String codigo, double peso, Endereco endereco) throws DestinoInvalidoException {
        super(codigo, peso, endereco);
        this.historicoRastreamento = new HistoricoRastreamento("Pedido padrão registrado");
    }

    public PedidoPadrao(String codigo, double peso) throws DestinoInvalidoException {
        super(codigo, peso);
        this.historicoRastreamento = new HistoricoRastreamento("Pedido padrão registrado");
    }

    @Override
    public double calcularCustoTotal() {
        return calcularCustoBasePorPeso();
    }

    public void registrarEventoRastreamento(String descricao) {
        historicoRastreamento.registrarEvento(descricao);
    }

    public HistoricoRastreamento getHistoricoRastreamento() {
        return historicoRastreamento;
    }

    @Override
    public String statusAtual() {
        return "[PedidoPadrao " + getCodigo() + "] " + historicoRastreamento.obterStatusAtual();
    }
}
