// Ex. 6
package br.edu.infnet.web;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HistoricoRastreamento {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    private final List<String> eventos;

    public HistoricoRastreamento() {
        this.eventos = new ArrayList<>();
    }

    public HistoricoRastreamento(String eventoInicial) {
        this();
        registrarEvento(eventoInicial);
    }

    public void registrarEvento(String descricao) {
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("A descrição do evento de rastreamento não pode ser vazia.");
        }
        String timestamp = LocalDateTime.now().format(FORMATO);
        eventos.add("[" + timestamp + "] " + descricao);
    }

    public String obterStatusAtual() {
        if (eventos.isEmpty()) {
            return "Sem eventos registrados";
        }
        return eventos.get(eventos.size() - 1);
    }

    public List<String> getEventos() {
        return Collections.unmodifiableList(eventos);
    }

    @Override
    public String toString() {
        return String.join(" -> ", eventos);
    }
}
