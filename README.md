# Gestão de Condomínios — Controle de Contas de Energia

Projeto desenvolvido em Java com foco em **Programação Orientada a Objetos (POO)** para gerenciar o registro de imóveis e o histórico mensal de suas contas de energia elétrica.

---

## Funcionalidades

- **Registro automático de imóveis:** Cada instância de `Imovel` recebe um código sequencial único (`codigoRegistro`) controlado por um contador estático da classe.
- **Armazenamento mensal:** Cada imóvel gerencia um vetor com capacidade para até **12 contas de energia** (`ContaEnergia`).
- **Cálculo de consumo e tarifa:** Cálculo automático do consumo mensal (`leituraAtual - leituraAnterior`) e do valor total da fatura.
- **Análises e consultas por imóvel:**
  - Cálculo do valor médio das contas cadastradas (`calcularValorMedioContas`).
  - Identificação da conta de maior valor (`contaMaisCara`).
  - Listagem de todas as contas com valor acima da média (`resumoContasValorAcimaDaMedia`).
  - Busca de uma fatura específica pelo mês de referência (`getContaPorMes`).
  - Comparação de valores entre duas contas distintas (`comparaValorContaEnergia`).

---

## Guia de Uso (Passo a Passo no Código)

Abaixo está o fluxo completo de como utilizar as classes `Imovel` e `ContaEnergia` na classe principal (`App.java`):

### 1. Cadastrar um Imóvel
Ao instanciar um novo `Imovel`, o sistema gera automaticamente um código sequencial único controlado pelo contador estático da classe:

```java
Imovel imovel1 = new Imovel();

// Ou utilizando um vetor de imóveis:
Imovel[] imoveis = new Imovel[5];
imoveis[0] = new Imovel();
```

### 2. Criar e Vincular Contas de Energia ao Imóvel
Crie as instâncias de `ContaEnergia` informando as leituras e o mês de referência, e adicione-as ao imóvel desejado (limite de 12 contas por imóvel):

```java
ContaEnergia contaJan = new ContaEnergia(1000, 1150, "Janeiro");
ContaEnergia contaFev = new ContaEnergia(1150, 1230, "Fevereiro");

imoveis[0].adicionarContaEnergia(contaJan);
imoveis[0].adicionarContaEnergia(contaFev);
```

### 3. Consultar Relatórios e Análises do Imóvel
Com as contas cadastradas, extraia os indicadores diretamente a partir do objeto `Imovel`:

```java
// Calcular a média dos valores de todas as contas do imóvel
double media = imoveis[0].calcularValorMedioContas();

// Descobrir o valor da conta mais cara
double maiorValor = imoveis[0].contaMaisCara();

// Buscar uma conta específica pelo mês
ContaEnergia contaBusca = imoveis[0].getContaPorMes("Janeiro");

// Listar todas as contas que ficaram acima da média do imóvel
ContaEnergia[] acimaDaMedia = imoveis[0].resumoContasValorAcimaDaMedia();
```

### 4. Comparar Valores Entre Duas Contas
Para comparar duas contas de energia de um imóvel específico (ou até de imóveis diferentes), siga os passos abaixo:

1. Crie uma variável do tipo `ContaEnergia`, acesse a posição do imóvel desejada seguida por `.getContaPorMes()` e passe como parâmetro o mês da conta que deseja comparar.
2. Repita o passo 1 para buscar a segunda conta (informando o outro mês).
3. Chame o método `.comparaValorContaEnergia()` a partir da primeira variável, passando a segunda como parâmetro (validando antes se ambas existem).

```java
ContaEnergia marco = imoveis[0].getContaPorMes("Março");
ContaEnergia abril = imoveis[0].getContaPorMes("Abril");

if (marco != null && abril != null) {
    System.out.println(marco.comparaValorContaEnergia(abril));
}
```

---

## Diagrama de Classes (UML)

A estrutura abaixo representa o relacionamento entre `Imovel` e `ContaEnergia`, além da dependência da classe executável `App`:

![Diagrama de Classes UML](diagrama.png)

---

## Estrutura do Projeto

- `src/main/java/projectsource/Imovel.java` — Classe responsável por armazenar os dados do imóvel e gerenciar o vetor de contas de energia.
- `src/main/java/projectsource/ContaEnergia.java` — Classe que modela cada fatura mensal, suas leituras e cálculos de valor.
- `src/main/java/projectsource/App.java` — Classe principal (`main`) contendo a simulação de cadastro de imóveis, inserção de contas e exibição dos relatórios no console.

---

## Tecnologias Utilizadas

- **Java** (Programação Orientada a Objetos)
- **Apache Maven** (`pom.xml`)
- **Apache NetBeans**
- **Draw.io** (Modelagem UML)

---

## Como Executar o Projeto

1. Clone este repositório na sua máquina:
   ```bash
   git clone [https://github.com/heitorrodrigues3-hub/Gestao-De-Condiminios.git](https://github.com/heitorrodrigues3-hub/Gestao-De-Condiminios.git)
   ```
2. Abra o projeto no **NetBeans** (ou outra IDE Java com suporte a Maven) através da opção **Open Project**.
3. Localize e execute a classe `App.java` (`Shift + F6` no NetBeans) para rodar a simulação e visualizar os resultados no console.