# 🧪 Projeto de Testes — Quicksort (JUnit + JaCoCo)

Este projeto demonstra o uso de **JUnit 5** e **JaCoCo** para testar e analisar cobertura de código em duas implementações do algoritmo **Quicksort** em Java:
- Uma versão **correta** (`QuicksortOK`)
- Uma versão **com defeito** (`QuicksortBugado`)

O objetivo é **ilustrar visualmente**:
- O comportamento de testes unitários bem-sucedidos e falhos  
- A **cobertura de código** medida por ferramentas automáticas  
- A importância do planejamento e validação de testes no ciclo de desenvolvimento

---

## ⚙️ Estrutura do Projeto

```
quicksort-tests/
│
├── pom.xml
├── src/
│   ├── main/java/demo/
│   │   ├── QuicksortOK.java
│   │   └── QuicksortBugado.java
│   │
│   └── test/java/demo/
│       ├── QuicksortOKTest.java
│       └── QuicksortBugadoTest.java
│
└── target/
    └── site/
        ├── jacoco/index.html          ← relatório de cobertura
        └── surefire-report.html       ← relatório de testes
```

---

## 🧩 Descrição das Classes

| Classe | Tipo | Descrição |
|--------|------|------------|
| **QuicksortOK** | Implementação correta | Ordena listas de `String` via Quicksort recursivo |
| **QuicksortBugado** | Implementação defeituosa | Erro proposital no laço `for` (`size() - 1`) ignora o último elemento |
| **QuicksortOKTest** | Teste JUnit | Todos os 3 testes passam ✅ |
| **QuicksortBugadoTest** | Teste JUnit | Apenas o primeiro teste passa; os dois últimos falham ❌ |

---

## 🧪 Entradas de Teste (casos usados)

```java
// QuicksortOKTest — todos passam (✅)
["abc"]                -> ["abc"]
["def", "abc"]         -> ["abc", "def"]
["abc", "def"]         -> ["abc", "def"]

// QuicksortBugadoTest — 1 passa (✅) e 2 falham (❌)
["abc"]                -> ["abc"]                // ✅ passa (não expõe o bug)
["def", "abc"]         -> ["abc", "def"]         // ❌ falha (bug ignora último elemento)
["abc", "def"]         -> ["abc", "def"]         // ❌ falha (mesmo motivo)
```

> **Ideias de expansão (edge cases)**  
> - lista vazia `[]`  
> - elementos repetidos `["a","a","b"]`  
> - strings com acentos/locale `["ação","Álgebra","algoritmo"]`  
> - maiúsculas/minúsculas `["a","B","b"]` (ordem lexicográfica depende de `compareTo`)  
> - listas grandes (testes de desempenho não unitários)

---

## ▶️ Comandos de Execução

### Rodar testes
```bash
mvn clean test
```

### Gerar relatórios HTML (testes + cobertura)
```bash
mvn clean test site -Dmaven.test.failure.ignore=true
```

### Abrir relatórios (Windows PowerShell)
```powershell
start ".\target\site\surefire-report.html"   # HTML com ✅/❌ dos testes
start ".\target\site\jacoco\index.html"      # HTML de cobertura (linhas/branches)
```

> Se quiser que o build **nunca quebre** por falhas de teste, adicione no `pom.xml` (plugin `maven-surefire-plugin`):
> ```xml
> <configuration>
>   <testFailureIgnore>true</testFailureIgnore>
> </configuration>
> ```

---

## 📦 Bibliotecas e Plugins (geram os HTMLs)

### JUnit 5 — **framework de testes**
- **Dependência:** `org.junit.jupiter:junit-jupiter`
- **Uso:** anotações `@Test`, asserções `Assertions.assertEquals(...)`
- **Integração:** executado pelo **Maven Surefire Plugin**

### Maven Surefire Plugin — **execução de testes + relatório HTML**
- **Plugin:** `org.apache.maven.plugins:maven-surefire-plugin`
- **Gera:** `target/site/surefire-report.html` com a lista de testes (✅/❌), tempo, stacktrace de falhas.

### JaCoCo Maven Plugin — **cobertura de código + relatório HTML**
- **Plugin:** `org.jacoco:jacoco-maven-plugin`
- **Fase `prepare-agent`:** injeta o agente Java (`-javaagent:...`) na execução dos testes.
- **Fase `report`:** constrói o HTML em `target/site/jacoco/index.html` mostrando:
  - **Instruções** e **branches** cobertos/não cobertos,
  - Resumo por **pacote/classe/método**,
  - Linhas em **verde** (cobertas) e **vermelho** (não cobertas).

### Maven Site Plugin — **agregador dos relatórios**
- **Plugin:** `org.apache.maven.plugins:maven-site-plugin`
- **Gera o site** do projeto e agrega os relatórios (Surefire/JaCoCo) em `target/site/`.

---

## 🧭 Fluxo de Geração dos HTMLs

1. `mvn test`  
   - Surefire executa os testes JUnit.  
   - JaCoCo (agente) coleta dados de cobertura (`jacoco.exec`).

2. `mvn site`  
   - **Surefire Report** produz o `surefire-report.html` (status de testes).  
   - **JaCoCo Report** transforma `jacoco.exec` em HTML navegável (`jacoco/index.html`).  
   - **Site Plugin** agrega tudo em `target/site/`.

---

## 🔍 Como interpretar os relatórios

- **surefire-report.html**  
  - Tabela de testes por classe/método.  
  - ✅ Sucesso | ❌ Falha | ⏭️ Ignorado.  
  - Em caso de falha, veja o **stacktrace** e a diferença *expected vs actual*.

- **jacoco/index.html**  
  - **Cores**: verde (coberto), vermelho (não coberto).  
  - **Métricas**: Instruções (%), Branches (%), Linhas/Classes/Métodos cobertos.  
  - Clique na classe para ver **linha a linha** o que foi exercitado.

---

## 🧰 Troubleshooting rápido

- **“class, interface, enum, or record expected”**  
  - Geralmente **texto fora da classe** (caracteres ocultos/copiar-colar).  
  - Solução: recrie o arquivo, garantindo que a **1ª linha** seja `package demo;` e sem nada antes.

- **Relatório não abre**  
  - Confirme que rodou `mvn site`.  
  - Verifique os caminhos:  
    - `target/site/surefire-report.html`  
    - `target/site/jacoco/index.html`

- **Build que falha por testes (para fins didáticos)**  
  - Use `-Dmaven.test.failure.ignore=true` ou configure `testFailureIgnore` no Surefire.

---

## 👨‍🏫 Créditos
Exemplo desenvolvido para fins **didáticos** — disciplina de **Verificação, Validação e Teste de Software**  
**IFCE – Campus Maranguape**  
Autor: *Adriell Gomes Marques*  
Ano: **2025**
