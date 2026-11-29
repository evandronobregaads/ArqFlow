# ArqFlow — Sistema de Gestão de Projetos Arquitetônicos

**Projeto integrador da disciplina de Programação Orientada a Objetos (Java)**  
**Equipe:** Evandro Nóbrega e Ana Catarina

## Sobre o projeto

O **ArqFlow** é um sistema acadêmico de console desenvolvido em **Java** para apoiar a organização de um escritório de arquitetura. Ele reúne o cadastro de clientes, o gerenciamento de projetos residenciais e comerciais, o acompanhamento das etapas de desenvolvimento e o controle de contratos e parcelas.

O projeto foi desenvolvido para aplicar, em um cenário próximo à prática profissional, os conceitos estudados em Programação Orientada a Objetos (POO).

> **Escopo:** aplicação de console, com dados armazenados em memória durante a execução. Ao encerrar o programa, os cadastros e pagamentos feitos naquela sessão não são salvos em banco de dados ou arquivos.

## Funcionalidades

### Clientes

- Cadastrar clientes e impedir códigos duplicados.
- Listar e consultar clientes pelo código.
- Atualizar e-mail e telefone.
- Desativar clientes, respeitando os vínculos com projetos que ainda não foram concluídos ou cancelados.

### Projetos arquitetônicos

- Cadastrar e consultar **projetos residenciais e comerciais** vinculados a clientes ativos.
- Atualizar nome e área enquanto o projeto estiver em orçamento.
- Calcular honorários segundo o tipo, a área e a complexidade.
- Gerenciar os estados: `ORCAMENTO`, `CONTRATADO`, `EM_ANDAMENTO`, `CONCLUIDO` e `CANCELADO`.
- Acompanhar as etapas, na sequência: `BRIEFING`, `ESTUDO_PRELIMINAR`, `ANTEPROJETO` e `PROJETO_EXECUTIVO`.
- Exibir o relatório dos projetos cadastrados e um relatório de **honorários calculados/previstos**.

### Contratos e pagamentos

- Gerar contratos vinculados a projetos contratados.
- Selecionar cobrança **à vista** ou **parcelada**.
- Gerar parcelas com valores e vencimentos, ajustando os centavos na última parcela quando necessário.
- Consultar a situação das parcelas (`PENDENTE`, `ATRASADA` ou `PAGA`).
- Registrar pagamentos, bloquear quitações duplicadas e consultar total recebido e saldo pendente.

## Tecnologias e conceitos de POO

- **Java 21** e biblioteca padrão do Java (sem dependências externas).
- **Classes e objetos**, atributos, métodos e construtores.
- **Encapsulamento** e validação de dados.
- **Herança:** `ProjetoResidencial` e `ProjetoComercial` estendem `Projeto`.
- **Abstração:** `Projeto` é uma classe abstrata com métodos abstratos.
- **Polimorfismo e sobrescrita:** cálculo de honorários específico para cada tipo de projeto, usando referências do tipo `Projeto`.
- **Interface:** `PlanoCobranca`, implementada por `CobrancaAVista` e `CobrancaParcelada`.
- **Associação, agregação e composição:** cliente vinculado ao projeto; escritório reúne clientes e projetos; projeto possui suas etapas; contrato vincula projeto e parcelas.
- **Enums:** `StatusProjeto`, `ComplexidadeProjeto`, `TipoEtapa` e `SituacaoParcela`.
- **ArrayList:** coleções de clientes, projetos, etapas, contratos e parcelas.
- **Scanner**, `switch` e estruturas de repetição para o menu interativo; `LocalDate` para datas.

## Estrutura do código

```text
ArqFlow/
├── README.md
└── src/
    ├── Main.java
    └── arqflow/
        ├── Cliente.java
        ├── Projeto.java
        ├── ProjetoResidencial.java
        ├── ProjetoComercial.java
        ├── EtapaProjeto.java
        ├── Escritorio.java
        ├── Contrato.java
        ├── Parcela.java
        ├── PlanoCobranca.java
        ├── CobrancaAVista.java
        ├── CobrancaParcelada.java
        ├── StatusProjeto.java
        ├── ComplexidadeProjeto.java
        ├── TipoEtapa.java
        └── SituacaoParcela.java
```

`Main.java` concentra a interação com o usuário; as classes do pacote `arqflow` implementam as regras de negócio.

## Como executar

**Pré-requisitos:** JDK 21 instalado. O IntelliJ IDEA é opcional.

### Pelo IntelliJ IDEA

1. Clone o repositório e abra a pasta do projeto no IntelliJ IDEA.
2. Configure o **Project SDK** para Java 21 e, caso necessário, marque `src` como **Sources Root**.
3. Abra `src/Main.java`.
4. Execute `Main.main()`.
5. Utilize o menu pelo console.

### Pelo terminal (Windows PowerShell)

Na pasta em que deseja baixar o projeto:

```powershell
git clone --branch integracao-arqflow https://github.com/evandronobregaads/ArqFlow.git
cd ArqFlow

$arquivos = @(Get-ChildItem .\src\arqflow\*.java | ForEach-Object { $_.FullName })
javac -encoding UTF-8 -d out $arquivos .\src\Main.java
java -cp out Main
```

O comando `javac` compila as classes para a pasta `out`, e o comando `java` inicia o menu. Para Linux/macOS, a compilação equivalente a partir da raiz do projeto é `javac -encoding UTF-8 -d out src/arqflow/*.java src/Main.java`, seguida de `java -cp out Main`.

## Menu principal

| Opção | Operação |
|:---:|---|
| 1 | Listar clientes |
| 2 | Consultar clientes |
| 3 | Listar projetos |
| 4 | Consultar projeto |
| 5 | Relatório de honorários |
| 6 | Cadastrar cliente |
| 7 | Cadastrar projeto |
| 8 | Atualizar cliente |
| 9 | Atualizar projeto |
| 10 | Desativar cliente |
| 11 | Gerenciar andamento do projeto |
| 12 | Gerenciar contrato e parcelas |
| 13 | Gerenciar pagamentos |
| 0 | Sair |

Os códigos de consulta são normalizados para maiúsculas; por exemplo, `res001` é interpretado como `RES001`.

## Dados iniciais para demonstração

A `Main` inicia com dois clientes e dois projetos de exemplo:

| Código | Cliente | Código do projeto | Projeto | Tipo |
|---|---|---|---|---|
| `CLI001` | ANA | `RES001` | CASA ACBS | Residencial |
| `CLI002` | EVANDRO | `COM001` | CROSSFIT | Comercial |

Os projetos começam no estado `ORCAMENTO`. Os honorários dos exemplos, antes de qualquer atualização, são:

- **RES001:** 160 m² × R$ 60,00 × 1,45 (complexidade média) = **R$ 13.920,00**.
- **COM001:** (320 m² × R$ 80,00 × 1,60) + R$ 500,00 = **R$ 41.460,00**.

Esses valores são parâmetros ilustrativos definidos no código para o exercício acadêmico.

## Roteiro de uso e demonstração

O roteiro abaixo utiliza os dados iniciais e as **opções já existentes no menu**:

1. **Consultar o projeto:** selecione `4` e digite `res001` para visualizar os dados e o status atual.
2. **Contratar:** selecione `11`, informe `RES001` e escolha `1 - CONTRATADO`.
3. **Gerar contrato:** selecione `12`, informe `RES001`, escolha a modalidade `2 - PARCELADO`, digite `3` parcelas e um primeiro vencimento no formato `AAAA-MM-DD` (ex.: `2026-12-10`). A aplicação cria o contrato nº 1, com três parcelas de **R$ 4.640,00**.
4. **Iniciar o projeto:** selecione `11`, informe `RES001` e escolha `2 - EM ANDAMENTO`. O menu verifica a existência do contrato antes de iniciar.
5. **Demonstrar uma operação inválida:** ainda na opção `11`, tente `3 - CONCLUÍDO` com etapas pendentes. A operação será recusada.
6. **Concluir as etapas:** pela opção `11`, escolha `5 - CONCLUIR ETAPA` para cada etapa, na ordem: Briefing, Estudo Preliminar, Anteprojeto e Projeto Executivo. Repita a operação até concluir as quatro.
7. **Concluir o projeto:** na opção `11`, escolha `3 - CONCLUÍDO`.
8. **Registrar pagamento:** selecione `13`, informe o contrato `1`, escolha a parcela `1` e digite a data de pagamento em `AAAA-MM-DD`. O sistema mostra o total recebido (**R$ 4.640,00**) e o saldo pendente (**R$ 9.280,00**).
9. **Testar o bloqueio de pagamento duplicado:** tente pagar novamente a parcela 1; a operação deverá ser recusada.
10. **Consultar os relatórios:** use `3` para os projetos e `5` para os honorários calculados.

**Observação:** o relatório da opção `5` apresenta honorários calculados dos projetos cadastrados; ele não representa o total de pagamentos efetivamente recebidos.

## Regras de negócio implementadas

1. Não são permitidos clientes ou projetos com códigos duplicados no escritório.
2. Um projeto só pode ser cadastrado se estiver vinculado a um cliente cadastrado e ativo.
3. Nome e área de um projeto só podem ser atualizados enquanto seu status for `ORCAMENTO`, com dados válidos.
4. O projeto inicia em `ORCAMENTO` e só pode passar para `CONTRATADO` a partir desse estado.
5. Para iniciar (`EM_ANDAMENTO`), o projeto deve estar `CONTRATADO`; no menu, também deve possuir contrato financeiro gerado.
6. As etapas só podem ser concluídas com o projeto `EM_ANDAMENTO` e seguindo a sequência estabelecida.
7. O projeto só pode passar para `CONCLUIDO` quando todas as etapas estiverem concluídas.
8. O cancelamento é permitido em `ORCAMENTO`, `CONTRATADO` ou `EM_ANDAMENTO`, mas não após a conclusão ou outro cancelamento.
9. Um cliente com projetos ainda não concluídos nem cancelados não pode ser desativado.
10. O menu impede gerar dois contratos para o mesmo projeto.
11. Parcelas precisam possuir valores válidos; uma parcela já paga não pode ser quitada novamente.
12. Os parcelamentos usam vencimentos mensais e ajustam a última parcela para preservar o total contratado.

## Participação da dupla

**Evandro Nóbrega:** desenvolvimento do domínio de clientes e projetos, incluindo a classe abstrata `Projeto`, suas especializações, etapas, enums e regras de ciclo de vida; implementação e integração do menu interativo e testes.

**Ana Catarina:** desenvolvimento do domínio financeiro, incluindo `Contrato`, `Parcela`, a interface `PlanoCobranca` e suas implementações, além da classe `Escritorio` e relatórios.

**Trabalho conjunto:** planejamento do sistema, integração entre os módulos, revisão das regras de negócio e testes manuais.

## Contexto acadêmico e documentação

O ArqFlow foi desenvolvido como projeto integrador de **Programação Orientada a Objetos em Java**, com proposta de apresentação prática de pelo menos **15 minutos**, participação de ambos os integrantes e demonstração de uma operação completa e de uma tentativa inválida bloqueada.

O **diagrama de classes UML** compõe a documentação acadêmica complementar e deve acompanhar a entrega, incluindo atributos e métodos principais, herança, interfaces, relacionamentos e multiplicidades.

---

**ArqFlow — Gestão arquitetônica com Java e Programação Orientada a Objetos.**
