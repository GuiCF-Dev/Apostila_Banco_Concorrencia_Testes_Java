# ☕ Java Básico — Parte 6 • Arquivos, concorrência e testes

Exercícios realizados na Faculdade Flamingo para praticar operações com arquivos, execução concorrente e automação de testes em Java.

## 📚 Exercícios e conteúdos

**15 exercícios**, numerados de 01 a 13, 17 e 18.

- Leitura, escrita, listagem, cópia e movimentação de arquivos com `Files` e `Path`.
- Concorrência com `Thread`, `AtomicInteger` e `ExecutorService`.
- Registro de mensagens com `java.util.logging.Logger`.
- Projeto Maven e testes com JUnit Jupiter para soma e validação de preço.

## 📂 Estrutura do repositório

```text
README.md   Apresentação e instruções
src/             Exercícios e métodos testados
test/            Exercicio08Test.java e Exercicio18Test.java
pom.xml          Configuração do Maven e do JUnit
```

## 🛠️ Ferramentas e requisitos

- **Java 17 ou superior** e **IntelliJ IDEA**.
- **Maven** para gerenciamento de dependências e execução do build.
- **Git e GitHub** para versionamento e publicação do repositório.
- **JUnit Jupiter** para os testes automatizados.

## ▶️ Como executar

1. Abra o `pom.xml` como projeto no IntelliJ IDEA e selecione um JDK 17 ou superior.
2. Aguarde a sincronização do Maven. A primeira importação precisa baixar as dependências.
3. Execute o `main` de uma classe em `src` pelo ícone ▶. Para rodar os testes, abra o terminal na raiz do repositório e use:

```bash
mvn test
```

Também é possível executar as classes de teste diretamente pelo IntelliJ.

## 🧪 Exemplo para começar

Execute `src/Exercicio01.java` para criar e ler `mensagem.txt` no diretório de trabalho. Execute `Exercicio07` para conferir o contador concorrente.
