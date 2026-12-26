# ☕ Java Estudos

Repositório dedicado ao meu processo de aprendizagem em **Java**, com exercícios práticos, exemplos de código e aplicação dos principais conceitos da linguagem.

O objetivo deste projeto é consolidar os fundamentos necessários para a minha formação como **Desenvolvedor Backend Java**.

---

## 🎯 Objetivos

* Consolidar os fundamentos da linguagem Java
* Praticar **Programação Orientada a Objetos (POO)**
* Entender e aplicar Collections, Streams e Optional
* Trabalhar com tratamento de exceções
* Aplicar princípios **SOLID** e **Design Patterns**
* Desenvolver código mais organizado e reutilizável
* Criar uma base sólida para projetos Backend

---

## 📚 Conteúdos estudados

### Programação Orientada a Objetos

* Classes e objetos
* Encapsulamento, composição, herança e abstração
* Interfaces, classes abstratas e polimorfismo
* `@Override`
* `enum` e Generics

### Collections e manipulação de dados

* `List` e `ArrayList`
* `Set`, `HashSet`, `LinkedHashSet` e `TreeSet`
* `Map`, `HashMap`, `LinkedHashMap` e operações como `computeIfAbsent`, `merge` e `replaceAll`
* `Queue`, `Deque`, `PriorityQueue` e `Stack`
* `Comparator` e `Comparable`
* `Optional`
* Lambda Expressions e Streams API (operações de transformação, redução, busca, ordenação e contagem)

### Tratamento de exceções

* `try`
* `catch`
* `finally`
* `throw`
* `throws`

### Boas práticas e padrões

* **SOLID**, com revisão e projeto final em `src/poo/solid/`
* **Design Patterns** (19): Adapter, Builder, Chain of Responsibility, Command, Decorator, Facade, Factory, Factory Method, Iterator, Interpreter, Mediator, Memento, Observer, Proxy, Singleton, State, Strategy, Template Method e Visitor

---

## 🗂️ Organização do projeto

Os exercícios estão separados por assunto para facilitar a revisão e manter o código organizado.

```text
src/
├── collections/
│   ├── Listas/
│   ├── conjuntos/
│   ├── filas/
│   ├── mapas/
│   ├── stream/
│   ├── optional/
│   ├── execoes/
│   ├── generics/
│   ├── interfaces/
│   ├── abstratas/
│   └── enums/
├── poo/
│   ├── abstracao/
│   ├── composicao/
│   ├── encapsulamento/
│   ├── solid/
│   └── designpatterns/
└── Sets/
```

---

## 🛠️ Tecnologias e ferramentas

* **Java**
* **IntelliJ IDEA**
* **Git**
* **GitHub**

---

## 🚀 Como executar

Clone o repositório:

```bash
git clone https://github.com/AlonsoFavero/java-estudos.git
```

Abra o projeto no IntelliJ IDEA e execute as classes de teste disponíveis em cada pacote (as classes `Teste*` têm `main`).

Pelo terminal, a partir da raiz do repositório:

```bash
javac -d out $(find src -name '*.java')
java -cp out collections.stream.testes.TesteStreamBasica
```

---

## 📈 Status do projeto

Em andamento. O repositório reúne a base de fundamentos, POO, collections, streams, SOLID e design patterns, e continuará sendo utilizado como material de revisão e evolução durante minha formação em desenvolvimento Backend.

---

## 👨‍💻 Autor

**Alonso Favero Filho**

Estudante de **Análise e Desenvolvimento de Sistemas** e **Desenvolvedor Backend em formação**.
