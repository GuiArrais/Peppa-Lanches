# 🍔 Exercício BDD – Hamburgueria Peppa Lanches

Projeto de testes BDD (Behavior Driven Development) utilizando **Cucumber** e **JUnit** para validar o sistema de pedidos de uma hamburgueria.

## 📋 Descrição do Projeto

Este projeto implementa testes automatizados em BDD para o sistema de pedidos da **Peppa Lanches**, uma hamburgueria que oferece itens como x-bacon, x-salada e batata frita. Os testes validam:

- Pedidos de itens existentes no cardápio
- Tratamento de itens inexistentes
- Validação de quantidades inválidas
- Aplicação de descontos
- Cálculo do tempo estimado de preparo

## 🗂️ Estrutura do Projeto

```
hamburgueria-bdd
├─ pom.xml
├─ README.md
└─ src
   ├─ main
   │  └─ java
   │     └─ peppa.hamburgueria
   │        ├─ CardapioService.java      # Serviço de gerenciamento do cardápio
   │        └─ PedidoService.java        # Serviço de processamento de pedidos
   └─ test
      ├─ java
      │  ├─ steps
      │  │  ├─ PedidoSteps.java          # Implementação dos steps em PT-BR
      │  │  └─ ParameterTypes.java       # Tipos customizados de parâmetros
      │  └─ runner
      │     └─ RunnerTest.java           # Runner JUnit para executar os testes
      └─ resources
         └─ features
            └─ pedidos.feature            # Cenários BDD em Gherkin (PT-BR)
```

## 🧪 Cenários de Teste

O arquivo `pedidos.feature` contém 5 cenários de teste:

1. **@feliz** - Pedido simples de item existente
2. **@inexistente** - Pedido de item inexistente
3. **@quantidade** - Pedido com quantidade inválida
4. **@desconto** - Pedido com desconto de 10%
5. **@sla** - Cálculo do tempo estimado de preparo

## 📚 Regras de Negócio Implementadas

- Os nomes dos itens devem corresponder exatamente ao cardápio
- Itens inexistentes retornam: **"Item indisponível no cardápio"**
- Quantidades inválidas (≤ 0) retornam: **"Quantidade inválida"**
- Tempo estimado de preparo: **8 + (2 × quantidade total)** minutos

## 🛠️ Tecnologias Utilizadas

- **Java 11**
- **Maven 3.6+**
- **Cucumber 7.20.1** (BDD Framework)
- **JUnit Jupiter 5.11.3** (Framework de testes)
- **JUnit Platform Suite 1.11.3** (Execução de testes)

## 🚀 Como Executar

### Pré-requisitos

- Java 11 ou superior
- Maven 3.6 ou superior

### Compilar o projeto

```bash
mvn clean compile
```

### Executar os testes

```bash
mvn test
```

### Executar testes com tags específicas

```bash
# Executar apenas o cenário feliz
mvn test -Dcucumber.filter.tags="@feliz"

# Executar cenários de erro
mvn test -Dcucumber.filter.tags="@inexistente or @quantidade"
```

## 📊 Relatórios

Após a execução dos testes, os relatórios são gerados em:

- **HTML**: `target/cucumber-reports.html`
- **JSON**: `target/cucumber.json`
- **Surefire Reports**: `target/surefire-reports/`

## ✅ Resultado dos Testes

```
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

Todos os 5 cenários foram implementados e estão passando com sucesso! ✨

## 👥 Autores

Exercício desenvolvido para a disciplina de **Garantia de Qualidade de Software (GQS)** - 2025/2

## 📝 Licença

Este projeto é de uso acadêmico.
