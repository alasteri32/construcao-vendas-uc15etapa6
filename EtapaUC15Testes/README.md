# EtapaUC15Testes

Projeto NetBeans (Maven) com os testes unitários **JUnit 5** da camada de
negócio do sistema Construção Vendas (projeto `EtapaUC15Refatorado`).

O código de produção é lido da pasta `../src`; os testes ficam em
`src/test/java`. Os repositórios usados são os **em memória**, então não é
necessário banco de dados.

## Executar
- NetBeans: *File > Open Project* nesta pasta → clique direito → **Test** (Alt+F6).
- Terminal: `mvn test`

## Cobertura (46 testes)
| Classe de teste | Alvo |
|---|---|
| CpfValidatorTest | validação de CPF |
| VendaTest | subtotal do item e total da venda |
| ClienteServiceTest | cadastro de cliente |
| ProdutoServiceTest | cadastro de produto e estoque |
| VendaServiceTest | carrinho, total e baixa de estoque |
| AutenticacaoServiceTest | login |

Os IDs (CT-xxx) de cada teste correspondem ao Plano de Testes.
