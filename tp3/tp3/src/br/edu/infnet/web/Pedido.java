// Ex. 2, 3, 7
package br.edu.infnet.web;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public abstract class Pedido {

    public static final double VALOR_POR_QUILO = 5.0;

    private static final List<String> CIDADES_ATENDIDAS = List.of(
            "Rio de Janeiro",
            "São Paulo",
            "Belo Horizonte",
            "Curitiba",
            "Porto Alegre",
            "Salvador",
            "Brasília",
            "Recife",
            "Fortaleza",
            "Barcarena"
    );

    private String codigo;
    private double peso;
    private Endereco endereco;
    private Prioridade prioridade;
    private LocalDateTime dataCriacao;

    private static int totalPedidosCriados = 0;

    public Pedido(String codigo, double peso, Endereco endereco, Prioridade prioridade) throws DestinoInvalidoException {
        if (peso <= 0) {
            throw new IllegalArgumentException("O peso do pedido deve ser maior que zero. Peso informado: " + peso);
        }
        validarDestino(endereco);

        this.codigo = codigo;
        this.peso = peso;
        this.endereco = endereco;
        this.prioridade = prioridade;
        this.dataCriacao = LocalDateTime.now();
        totalPedidosCriados++;
    }

    public Pedido(String codigo, double peso, Endereco endereco) throws DestinoInvalidoException {
        this(codigo, peso, endereco, Prioridade.PADRAO);
    }

    public Pedido(String codigo, double peso) throws DestinoInvalidoException {
        this(codigo, peso, new Endereco("Centro de Distribuicao Principal, 100", "Rio de Janeiro"), Prioridade.PADRAO);
    }

    private static void validarDestino(Endereco endereco) throws DestinoInvalidoException {
        if (endereco == null || endereco.getCidade() == null || endereco.getCidade().isBlank()) {
            throw new DestinoInvalidoException("Endereço ou cidade de destino não informado.");
        }

        boolean atendida = false;
        for (String cidade : CIDADES_ATENDIDAS) {
            if (cidade.equalsIgnoreCase(endereco.getCidade().trim())) {
                atendida = true;
                break;
            }
        }

        if (!atendida) {
            throw new DestinoInvalidoException(
                    "Cidade de destino não atendida: '" + endereco.getCidade() + "'. Cidades atendidas: " + CIDADES_ATENDIDAS
            );
        }
    }

    // Ex. 3: contrato obrigatório para todas as subclasses de Pedido
    public abstract double calcularCustoTotal();

    protected double calcularCustoBasePorPeso() {
        return this.peso * VALOR_POR_QUILO;
    }

    public void impressao() {
        double custoTotal = calcularCustoTotal();
        System.out.printf(
                "%-14s %-8s %-19s %-9s %6.2f kg %-35s R$%7.2f%n",
                getClass().getSimpleName(),
                prioridade,
                getDataCriacaoFormatada(),
                codigo,
                peso,
                endereco,
                custoTotal
        );
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double novoPeso) {
        if (novoPeso <= 0) {
            throw new IllegalArgumentException("O peso do pedido deve ser maior que zero.");
        }
        this.peso = novoPeso;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) throws DestinoInvalidoException {
        validarDestino(endereco);
        this.endereco = endereco;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public String getDataCriacaoFormatada() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return dataCriacao.format(formato);
    }

    public static int getTotalPedidosCriados() {
        return totalPedidosCriados;
    }

    public static List<String> getCidadesAtendidas() {
        return CIDADES_ATENDIDAS;
    }

    public String obterResumo() {
        return String.format(
                "Tipo: %-14s | Código: %-7s | Peso: %6.2f kg | Prioridade: %-7s | Destino: %-35s | Custo Total: R$%7.2f | Criado em: %s",
                getClass().getSimpleName(), codigo, peso, prioridade, endereco, calcularCustoTotal(), getDataCriacaoFormatada()
        );
    }

    @Override
    public String toString() {
        return obterResumo();
    }
}
