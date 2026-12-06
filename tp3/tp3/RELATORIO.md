# Relatório de Entrega - +--- TP3 Fundamentos de Desenvolvimento com Java ---+

Continuação da evolução do sistema de pedidos iniciado no **TP2**, estruturado nos pacotes `br.edu.infnet.web` e `br.edu.infnet.teste` seguindo os padrões praticados nas aulas (`aulas_java`).

---

## Mapa dos Exercícios

| Exercício | Classes principais (`br.edu.infnet.web`) | Classe de teste (`br.edu.infnet.teste`) |
| :--- | :--- | :--- |
| **Ex. 1** | `PedidoExpresso` | `Ex1PedidoExpressoTeste` |
| **Ex. 2** | `Pedido` (abstrata), `PedidoPadrao`, `PedidoExpresso` | `Ex2HierarquiaTeste` |
| **Ex. 3** | `Pedido` (`calcularCustoTotal()` abstrato), `PedidoPadrao`, `PedidoExpresso` | `Ex3ContratoAbstratoTeste` |
| **Ex. 4** | `Pedido`, `PedidoPadrao`, `PedidoExpresso` | `Ex4PolimorfismoTeste` |
| **Ex. 5** | `Rastreavel`, `PedidoPadrao`, `PedidoExpresso`, `Devolucao` | `Ex5RastreavelTeste` |
| **Ex. 6** | `HistoricoRastreamento`, `PedidoPadrao`, `PedidoExpresso`, `Devolucao` | `Ex6ComposicaoRastreamentoTeste` |
| **Ex. 7** | `DestinoInvalidoException`, `Pedido`, `Endereco` | `Ex7ExcecoesTeste` |
| **Ex. 8** | `GravadorResumoPedidos` | `Ex8GravacaoArquivoTeste` |
| **Ex. 9** | `PainelSimulacao` | `Ex9PainelSimulacaoTeste` |

---

## Respostas Teóricas e Justificativas

### Exercício 3 - Por que declarar `calcularCustoTotal()` como `abstract` é mais seguro do que documentar em comentário?

Declarar `calcularCustoTotal()` como abstrato faz o compilador obrigar toda nova subclasse concreta a implementar sua própria regra de cálculo. Já um comentário depende apenas da atenção de quem programa, podendo ser ignorado conforme a equipe cresce. Assim, evita-se esquecimento em tempo de compilação e garante-se uma assinatura padronizada para toda a hierarquia.

---

### Exercício 4 - Por que a chamada polimórfica escolhe a implementação correta?

Mesmo usando referências do tipo `Pedido`, a JVM decide em tempo de execução (ligação dinâmica) qual versão de `calcularCustoTotal()` chamar com base no tipo real de cada objeto (`PedidoPadrao` ou `PedidoExpresso`), sem precisar de `if` ou `instanceof`.

---

### Exercício 6 - Comparação entre Herança, Composição e Interface no rastreamento

A **herança** ("é um") acoplaria classes sem relação real, já que `Devolucao` não é um `Pedido` e Java só permite herança simples. A **interface** (`Rastreavel`) resolve o polimorfismo definindo apenas o contrato `statusAtual()` para tipos distintos, enquanto a **composição** (`HistoricoRastreamento`, relação "tem um") reutiliza a lista de eventos sem duplicar código. Por isso, combinar interface com composição é a melhor escolha: oferece flexibilidade, baixo acoplamento e reaproveitamento limpo.

---

### Exercício 8 - Como o `try-with-resources` garante o fechamento automático do recurso

Recursos declarados em `try (...)` implementam `AutoCloseable`, fazendo o Java chamar `close()` automaticamente ao final do bloco `try`, tanto em execução normal quanto em caso de exceção no meio da escrita. Assim, o arquivo é fechado com segurança antes do `catch`, sem precisar de `finally` manual.
