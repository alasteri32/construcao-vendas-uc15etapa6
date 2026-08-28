# EtapaUC15Refatorado

Camada de regras de negócio do sistema **Construção Vendas**, extraída e
refatorada a partir do projeto desktop Java Swing da Etapa 1 do PI
(UC15), como preparação para a construção da versão web do sistema.

## Objetivo

Este projeto **não é uma nova aplicação Swing**. É o resultado de separar,
do projeto desktop original, tudo o que é **regra de negócio** e
**acesso a dados**, de tudo o que era **interface gráfica**. O objetivo é
que estas classes (modelos, serviços e repositórios) possam ser
reaproveitadas tanto pela interface desktop quanto por uma futura
interface web (ex.: Servlets/JSP, Spring Boot, etc.), sem duplicar
código nem regras.

## Estrutura de pacotes

```
com.vendas.model        Entidades de domínio (Cliente, Produto, Usuario, Venda, ItemVenda)
com.vendas.exception     Exceções de negócio e de persistência
com.vendas.util          Utilitários (validação de CPF)
com.vendas.repository    Interfaces de persistência (DIP)
com.vendas.repository.jdbc    Implementação MySQL/JDBC das interfaces acima
com.vendas.repository.memory  Implementação em memória (usada nos testes)
com.vendas.service       Regras de negócio (Cliente, Produto, Venda, Autenticação)
com.vendas.app           Main.java com os testes de todos os serviços
```

Veja o relatório (`Relatorio_Etapa2_UC15.docx`) para a explicação
detalhada de cada princípio SOLID aplicado, das refatorações realizadas
e dos padrões de projeto utilizados.

## Como executar os testes

O `main()` roda uma bateria de testes manuais contra implementações em
memória dos repositórios, então **não é necessário configurar um banco
de dados** para validar as regras de negócio:

### Pelo NetBeans
Abra a pasta do projeto como "Open Project" e use **Run > Run Project**
(F6). A classe principal já está configurada em
`nbproject/project.properties` (`main.class=com.vendas.app.Main`).

### Pela linha de comando
```bash
cd EtapaUC15Refatorado
find src -name "*.java" > sources.txt
javac -d out -encoding UTF-8 @sources.txt
java -Dstdout.encoding=UTF-8 -cp out com.vendas.app.Main
```

Saída esperada: `=== Resultado: 17/17 testes passaram ===`

## Ligando ao banco de dados real

Para usar o MySQL (banco `loja_construcao`, script em
`ProjetoDesktop-Etapa1/loja_construcao.sql`) em vez das implementações
em memória, basta trocar, na construção dos *services*:

```java
// Em memória (usado no Main.java para os testes):
ClienteRepository repo = new ClienteRepositoryMemoria();

// Banco real (para uso na aplicação web):
ClienteRepository repo = new ClienteRepositoryJdbc();
```

Nenhuma linha de `ClienteService`, `ProdutoService` ou `VendaService`
precisa mudar — essa é a prova prática do princípio da Inversão de
Dependência (DIP) e da Substituição de Liskov (LSP) aplicados neste
projeto.

O driver JDBC do MySQL (`mysql-connector-j`) precisa ser adicionado às
bibliotecas do projeto no NetBeans antes de usar
`ClienteRepositoryJdbc`/`ProdutoRepositoryJdbc` (Properties > Libraries
> Add JAR/Folder).
