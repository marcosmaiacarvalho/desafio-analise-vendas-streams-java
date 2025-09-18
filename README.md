# 📈 Desafio: Análise de Vendas (Streams)

Um programa que processa um grande volume de dados de vendas a partir de um arquivo `.csv` e gera um relatório consolidado da performance de cada vendedor.

---

### ▶️ **Como Executar**

Para rodar este projeto, é preciso ter o Java JDK (versão 8 ou superior) instalado.

#### Opção 1: Executando em uma IDE (Eclipse, IntelliJ, etc.)

1.  Clone este repositório.
2.  Importe o projeto na sua IDE.
3.  Crie uma "Run Configuration" para a classe `Program`.
4.  Na seção de **"Program Arguments"**, adicione o caminho relativo para o arquivo de dados de exemplo:
    ```
    data/vendas-exemplo.csv
    ```
5.  Execute a configuração. O resultado será exibido no console da IDE.

#### Opção 2: Executando via Linha de Comando (JAR)

1.  Gere um arquivo JAR executável (Runnable JAR) a partir do código-fonte.
2.  Em uma pasta final, coloque o `.jar` gerado e a pasta `data` do projeto.
3.  Abra um terminal nessa pasta e execute o comando:
    ```bash
    java -jar nome-do-seu-arquivo.jar data/vendas-exemplo.csv
    ```

---

### 📌 **Conceitos Aplicados**

* **Streams API:** Lógica de agregação e ordenação de dados feita de forma declarativa e performática.
* **Collectors Avançados:** Aplicação de `Collectors.groupingBy` com `Collectors.summingDouble`.
* **Imutabilidade:** As classes de domínio (`Sale`, `Seller`) foram projetadas para serem imutáveis.
* **Contrato `hashCode()` e `equals()`:** Implementação correta para o funcionamento da chave de agrupamento (`Seller`).
* **Gestão de Argumentos (`args[]`):** A aplicação recebe seu input via argumentos de linha de comando, tornando-a automatizável.

---

### ⚙️ **Principal Decisão de Design: Agrupamento por Objeto**

A principal decisão de design foi agrupar as vendas utilizando o objeto `Seller` como chave (`groupingBy(Sale::getSeller)`), em vez de uma `String`. Esta abordagem mantém o modelo de domínio mais rico, exige um entendimento profundo do contrato `hashCode()`/`equals()` e torna o sistema mais extensível.
