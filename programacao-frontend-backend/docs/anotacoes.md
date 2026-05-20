# Anotações — Atividade 1 (Java + UML)

Referência para consulta: diagrama de classes do sistema de viagens e uso básico do IntelliJ.

---

## Visão geral do sistema (diagrama)

Um **Cliente** faz **Contratações**. Cada contratação referencia um **Pacote**. O pacote tem um **destino** (**Localidade**) e vários **itens** (**ItemPacote**), que podem ser hospedagem, voo ou locação de veículo.

```
Cliente (Maria)
  └── Contratacao (valor, data)
        └── Pacote (descrição)
              ├── Localidade (destino)
              └── Itens: Hospedagem | TransladoAereo | LocacaoVeiculo
```

Projeto: `atividade-1/src/atv1/`

---

## Classes e atributos

| Classe | Atributos | Arquivo |
|--------|-----------|---------|
| Cliente | `nome`, `dataNascimento` | `Cliente.java` |
| Contratacao | `valor`, `dataContratacao` | `Contratacao.java` |
| Pacote | `descricao` | `Pacote.java` |
| Localidade | `descricao` | `Localidade.java` |
| ItemPacote | `preco` | `ItemPacote.java` |
| Hospedagem | `nomeHotel`, `endereco` (+ `preco` herdado) | `Hospedagem.java` |
| TransladoAereo | `companiaAerea`, `numeroVoo` (+ `preco`) | `TransladoAereo.java` |
| LocacaoVeiculo | `marca`, `modelo` (+ `preco`) | `LocacaoVeiculo.java` |

`Main.java` não faz parte do diagrama — serve só para montar um exemplo e imprimir no console.

---

## Conceitos UML e como viram código Java

### 1. Classe e encapsulamento

- **Classe** = molde de objeto (retângulo no diagrama).
- **Atributos** = dados que o objeto guarda.
- No Java: campos `private` + **getters** (`getNome()`) e **setters** (`setNome(...)`) para acessar de fora sem expor o campo diretamente.

```java
private String nome;

public String getNome() { return nome; }
public void setNome(String nome) { this.nome = nome; }
```

### 2. Herança (generalização)

No diagrama: setas com **triângulo vazio** das subclasses para **ItemPacote**.

- **ItemPacote** = classe pai (tem `preco`).
- **Hospedagem**, **TransladoAereo**, **LocacaoVeiculo** = filhas; herdam `preco` e ganham atributos próprios.

```java
public class Hospedagem extends ItemPacote {
    private String nomeHotel;
    // ...
}
```

**Por quê?** Evita repetir `preco` em três classes. Tudo que é comum fica na pai.

### 3. Associação simples

Seta de **Pacote** → **Localidade** e **Pacote** → **ItemPacote**.

- Um pacote **conhece** um destino e uma **lista** de itens.
- No código: referências (`Localidade localidade`, `List<ItemPacote> itensPacote`).

### 4. Agregação (losango vazio ◇)

**Contratacao** ◇ **Pacote**

- A contratação **usa** um pacote.
- O pacote pode existir **sem** aquela contratação (ex.: catálogo de pacotes).
- No código: `Contratacao` tem um campo `Pacote pacote`.

### 5. Composição (losango preto ◆)

**Cliente** ◆ **Contratacao**

- As contratações são tratadas como **parte** do cliente no modelo.
- No código: `Cliente` tem `List<Contratacao> contratacoes`.

**Composição vs agregação:** em Java os dois costumam ser listas ou referências. A diferença é mais **de significado no diagrama** (vida útil / “pertence a”) do que de sintaxe diferente.

### 6. Polimorfismo (uso prático no Main)

A lista é `List<ItemPacote>`, mas você pode guardar `Hospedagem`, `TransladoAereo`, `LocacaoVeiculo` dentro dela.

- Tratar tudo como `ItemPacote` no `for`.
- Usar `instanceof` (ou outros recursos) para saber o tipo real e mostrar detalhes (hotel, voo, carro).

Isso é **polimorfismo**: mesma referência (`ItemPacote`), comportamentos/detalhes diferentes conforme o tipo real.

---

## Relacionamentos — resumo rápido

| Símbolo no diagrama | Nome | De → Para | No projeto |
|---------------------|------|-----------|------------|
| ◆ (preto) | Composição | Cliente → Contratacao | `List<Contratacao>` em `Cliente` |
| ◇ (vazio) | Agregação | Contratacao → Pacote | `Pacote pacote` em `Contratacao` |
| → | Associação | Pacote → Localidade | `Localidade localidade` |
| → | Associação | Pacote → ItemPacote | `List<ItemPacote> itensPacote` |
| △ (vazio) | Herança | Subclasses → ItemPacote | `extends ItemPacote` |

---

## Como usar o IntelliJ IDEA (iniciante)

### Abrir o projeto

1. **File → Open**
2. Selecione a pasta **`atividade-1`** (a que tem `atividade-1.iml` e `.idea`)
3. **OK** — confie no projeto se o IntelliJ pedir

### Partes da tela

| Área | Função |
|------|--------|
| **Project** (esquerda) | Árvore de arquivos: `src → atv1 → *.java` |
| **Editor** (centro) | Código do arquivo aberto |
| **Run** (embaixo) | Saída ao executar o programa |

Se a barra lateral sumir: **View → Tool Windows → Project** (`Alt+1`).

### Executar o programa

1. Abra `Main.java`
2. Botão direito no arquivo → **Run 'Main.main()'**
   - Ou clique no ▶ verde ao lado de `public static void main`
3. Resultado na aba **Run** (cliente, pacote, itens, preços)

**Atalho:** cursor dentro de `main` → **Shift+F10**

### Editar e compilar

- Salvar: **Ctrl+S**
- Erros: sublinhado vermelho; passe o mouse para ver a mensagem
- Compilar tudo: **Build → Build Project** (**Ctrl+F9**)

### Criar nova classe Java

1. Botão direito na pasta `atv1`
2. **New → Java Class**
3. Digite o nome (ex.: `MinhaClasse`)

### JDK (se aparecer erro de Java/SDK)

1. **File → Project Structure → Project**
2. Em **SDK**, escolha JDK 17 ou 21
3. Se não houver: **Add SDK → Download JDK**

### Dicas úteis

- **Ctrl+clique** em um nome de classe → abre a definição
- **Ctrl+Space** → autocomplete
- **Ctrl+/** → comentar / descomentar linha
- **Alt+Enter** → sugestões de correção rápida

---

## Ordem sugerida para estudar o código

1. `ItemPacote.java` e as três subclasses (`extends`)
2. `Localidade.java` e `Pacote.java` (associações)
3. `Contratacao.java` (agregação com pacote)
4. `Cliente.java` (composição com lista de contratações)
5. `Main.java` (monta objetos e imprime — exemplo completo)

---

## Checklist: código alinhado ao diagrama?

- [x] Todas as classes e atributos do diagrama existem
- [x] Herança: três subclasses de `ItemPacote`
- [x] Cliente com lista de contratações (composição)
- [x] Contratação com referência a pacote (agregação)
- [x] Pacote com localidade e lista de itens
- [x] Getters/setters nos atributos

---

*Última atualização: atividade 1 — sistema de viagens (MBA).*
