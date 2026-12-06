// Ex. 1, 2, 3, 5, 6, 7
package br.edu.infnet.web;

public class PedidoExpresso extends Pedido implements Rastreavel {

    private double taxaUrgencia;
    private final HistoricoRastreamento historicoRastreamento;

    public PedidoExpresso(String codigo, double peso, Endereco endereco, Prioridade prioridade, double taxaUrgencia) throws DestinoInvalidoException {
        super(codigo, peso, endereco, prioridade);
        validarTaxaUrgencia(taxaUrgencia);
        this.taxaUrgencia = taxaUrgencia;
        this.historicoRastreamento = new HistoricoRastreamento("Pedido expresso registrado (envio prioritário)");
    }

    public PedidoExpresso(String codigo, double peso, Endereco endereco, double taxaUrgencia) throws DestinoInvalidoException {
        this(codigo, peso, endereco, Prioridade.URGENTE, taxaUrgencia);
    }

    public PedidoExpresso(String codigo, double peso, double taxaUrgencia) throws DestinoInvalidoException {
        super(codigo, peso);
        setPrioridade(Prioridade.URGENTE);
        validarTaxaUrgencia(taxaUrgencia);
        this.taxaUrgencia = taxaUrgencia;
        this.historicoRastreamento = new HistoricoRastreamento("Pedido expresso registrado (envio prioritário)");
    }

    private void validarTaxaUrgencia(double taxaUrgencia) {
        if (taxaUrgencia < 0) {
            throw new IllegalArgumentException("A taxa de urgência não pode ser negativa.");
        }
    }

    @Override
    public double calcularCustoTotal() {
        return calcularCustoBasePorPeso() + taxaUrgencia;
    }

    public double getTaxaUrgencia() {
        return taxaUrgencia;
    }

    public void setTaxaUrgencia(double taxaUrgencia) {
        validarTaxaUrgencia(taxaUrgencia);
        this.taxaUrgencia = taxaUrgencia;
    }

    public void registrarEventoRastreamento(String descricao) {
        historicoRastreamento.registrarEvento(descricao);
    }

    public HistoricoRastreamento getHistoricoRastreamento() {
        return historicoRastreamento;
    }

    @Override
    public String statusAtual() {
        return "[PedidoExpresso " + getCodigo() + "] " + historicoRastreamento.obterStatusAtual();
    }
}
