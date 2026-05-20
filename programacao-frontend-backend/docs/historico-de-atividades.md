# Histórico de atividades

Registro das atividades da disciplina **Programação Frontend e Backend**. Algumas atividades são em **Java** (backend / OO) e outras em **React** (frontend). Este arquivo serve para consulta rápida: o que foi pedido, o que foi entregue e qual stack foi usada.

---

## Índice

| # | Atividade | Tecnologia | Pasta |
|---|-----------|------------|-------|
| 1 | Sistema de viagens (diagrama UML) | Java | `atividade-1/` · enunciado: `enunciado-atividade-1.PNG` |

---

## Atividade 1 — Modelagem OO (sistema de viagens)

**Tecnologia:** Java  
**Pasta do projeto:** `atividade-1/`  
**IDE:** IntelliJ IDEA  
**Enunciado (fonte):** [`enunciado-atividade-1.PNG`](enunciado-atividade-1.PNG)  
**Anotações de estudo:** [`anotacoes.md`](anotacoes.md)

### O que foi solicitado

Conforme o arquivo do enunciado, a atividade consiste em **implementar em Java o diagrama de classes UML** de um sistema de contratação de pacotes de viagem. O documento traz o modelo completo (classes, atributos e relacionamentos); não há texto adicional além do diagrama.

**Domínio:** cliente contrata pacotes de viagem; cada pacote tem destino (localidade) e itens (hospedagem, voo, locação de veículo).

#### Classes e atributos (diagrama)

| Classe | Atributos |
|--------|-----------|
| `Cliente` | `nome`, `dataNascimento` |
| `Contratacao` | `valor`, `dataContratacao` |
| `Pacote` | `descricao` |
| `Localidade` | `descricao` |
| `ItemPacote` | `preco` |
| `Hospedagem` | `nomeHotel`, `endereco` (+ herda `preco`) |
| `TransladoAereo` | `companiaAerea`, `numeroVoo` (+ herda `preco`) |
| `LocacaoVeiculo` | `marca`, `modelo` (+ herda `preco`) |

#### Relacionamentos UML (diagrama)

| Tipo | Relação | Significado |
|------|---------|-------------|
| Composição ◆ | `Cliente` → `Contratacao` | Contratação faz parte do cliente |
| Agregação ◇ | `Contratacao` → `Pacote` | Contratação usa um pacote (pacote pode existir à parte) |
| Associação → | `Pacote` → `Localidade` | Pacote vinculado a um destino |
| Associação → | `Pacote` → `ItemPacote` | Pacote composto por um ou mais itens |
| Herança △ | `Hospedagem`, `TransladoAereo`, `LocacaoVeiculo` → `ItemPacote` | Subclasses da classe base de itens |

#### Conceitos de OO esperados na implementação

- **Encapsulamento:** atributos privados com getters e setters
- **Herança:** subclasses de `ItemPacote` com `extends`
- **Associação / agregação / composição:** referências entre objetos e listas (`Cliente` ↔ contratações, `Pacote` ↔ itens, etc.)

### O que foi entregue

| Item | Detalhe |
|------|---------|
| Classes do diagrama | 8 classes em `atividade-1/src/atv1/` |
| Herança | `Hospedagem`, `TransladoAereo`, `LocacaoVeiculo` com `extends ItemPacote` |
| Composição | `Cliente` com `List<Contratacao> contratacoes` |
| Agregação | `Contratacao` com referência `Pacote pacote` |
| Associações | `Pacote` com `Localidade localidade` e `List<ItemPacote> itensPacote` |
| Encapsulamento | Campos `private` + getters/setters em todas as classes |
| Demonstração | `Main.java` monta cliente, pacote, itens e imprime no console |
| Polimorfismo (extra) | `Main` percorre `List<ItemPacote>` e identifica tipo com `instanceof` |
| Documentação | Conceitos UML + guia IntelliJ em `anotacoes.md` |

**Arquivos principais:**

```
atividade-1/src/atv1/
├── Cliente.java
├── Contratacao.java
├── Pacote.java
├── Localidade.java
├── ItemPacote.java
├── Hospedagem.java
├── TransladoAereo.java
├── LocacaoVeiculo.java
└── Main.java
```

**Status:** concluída — implementação alinhada ao diagrama do enunciado (`enunciado-atividade-1.PNG`).

---

## Modelo para próximas atividades

Copie o bloco abaixo ao registrar uma nova atividade (Java ou React):

```markdown
## Atividade N — [título curto]

**Tecnologia:** Java | React | [outra]  
**Pasta do projeto:** `atividade-N/`  
**Enunciado (fonte):** `enunciado-atividade-N.*` (mesma pasta `docs/`, se houver)  
**Ferramentas:** IntelliJ | VS Code | Vite | etc.

### O que foi solicitado

[Resumo do enunciado — texto, PDF, imagem ou link]

### O que foi entregue

[Resumo do que foi implementado, arquivos relevantes, status]

**Status:** em andamento | concluída | pendente revisão
```

---

*Atualizar este arquivo ao concluir cada nova atividade da disciplina.*
