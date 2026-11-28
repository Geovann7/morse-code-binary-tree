
<h1 align="center">📡 Morse Code — Binary Tree</h1>

<p align="center">
  Decodificador de Código Morse com Árvore Binária
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/JavaFX-21.0.6-007396?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" />
  <img src="https://img.shields.io/badge/Binary_Tree-15803D?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Java_Sound-7C3AED?style=for-the-badge" />
  <img src="https://img.shields.io/badge/IntelliJ_IDEA-000000?style=for-the-badge&logo=intellijidea&logoColor=white" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Projeto-Acadêmico-8B5CF6?style=flat-square" />
  <img src="https://img.shields.io/badge/PUCPR-Engenharia%20de%20Software-B91C1C?style=flat-square" />
  <img src="https://img.shields.io/badge/Semestre-2026.2-2563EB?style=flat-square" />
  <img src="https://img.shields.io/badge/RA-02-16A34A?style=flat-square" />
  <img src="https://img.shields.io/badge/Atividade-TDE%2002-EA580C?style=flat-square" />
</p>

---

## 📖 Sobre o projeto

O Morse Code — Binary Tree é uma aplicação desktop
desenvolvida no quarto semestre do curso de Engenharia
de Software da Pontifícia Universidade Católica do
Paraná (PUCPR), durante a disciplina de Resolução de
Problemas Estruturados em Computação.

O projeto consiste na implementação de um decodificador
de Código Morse utilizando uma estrutura de dados
não linear baseada em uma árvore binária.

A aplicação permite inserir sequências de pontos e
traços, decodificar os caracteres correspondentes,
visualizar graficamente a organização do alfabeto
na árvore e reproduzir os sinais sonoros.

O desenvolvimento integra conceitos de estruturas
de dados, programação orientada a objetos,
interfaces gráficas e processamento de áudio.

---

## 🎯 Objetivos

- Compreender estruturas de dados não lineares.
- Implementar uma árvore binária para representar
  o alfabeto em Código Morse.
- Aplicar conceitos de inserção e percurso em árvores.
- Desenvolver um mecanismo de decodificação.
- Processar sequências de pontos e traços.
- Construir interfaces gráficas utilizando JavaFX.
- Representar visualmente os nós e suas conexões.
- Implementar a reprodução sonora do Código Morse.
- Aplicar conceitos de modularização e organização
  de código.
- Desenvolver o raciocínio lógico e algorítmico.

---

## ⚙️ Funcionalidades

### 🌳 Construção da árvore binária

- Inserção das 26 letras do alfabeto.
- Organização dos caracteres conforme o Código Morse.
- Posicionamento de pontos na subárvore esquerda.
- Posicionamento de traços na subárvore direita.
- Criação dinâmica de nós.
- Cálculo recursivo da altura da árvore.

### 🔤 Decodificação de Código Morse

- Entrada de sequências pelo usuário.
- Identificação de letras por meio de pontos e traços.
- Decodificação de palavras e frases.
- Separação de letras por espaços.
- Separação de palavras pelo caractere `/`.
- Representação de sequências inválidas pelo
  caractere `?`.
- Exibição do resultado na interface e no console.

### 🖥️ Interface gráfica

- Campo de entrada de Código Morse.
- Botão de decodificação.
- Botão de reprodução sonora.
- Exibição do resultado.
- Representação gráfica da árvore binária.
- Área de visualização com suporte à rolagem.

### 🔊 Reprodução sonora

- Geração de sinais sonoros utilizando Java Sound.
- Reprodução de pontos com duração curta.
- Reprodução de traços com duração prolongada.
- Intervalos entre sinais, letras e palavras.
- Execução do áudio em uma thread separada.
- Atualização da interface por meio de Platform.runLater.
- Tratamento de entradas e erros de reprodução.

---

## 🧠 Fundamentação teórica

### Código Morse

O Código Morse é um sistema de representação de
caracteres por meio de combinações de sinais curtos
(pontos) e sinais longos (traços).

Cada letra possui uma sequência específica que
permite sua identificação e transmissão.

### Árvore binária

Uma árvore binária é uma estrutura de dados não linear
na qual cada nó pode possuir até dois filhos.

Neste projeto, a navegação não é realizada por
comparação numérica entre os elementos, mas pela
sequência de símbolos do Código Morse.

| Símbolo | Direção |
|---------|---------|
| `.` | Filho esquerdo |
| `-` | Filho direito |

A raiz representa o início da sequência.

### Representação simplificada

```text
                     RAIZ
                   /      \
                 .          -
                E            T
              /   \        /   \
             I     A      N     M
            / \   / \    / \   / \
           S   U R   W  D   K G   O
```

Por exemplo, para decodificar a letra A:

```text
Código: .-

Raiz
  |
  +-- Esquerda (.)
       |
       E
       |
       +-- Direita (-)
            |
            A
```

O programa percorre a árvore até encontrar o
caractere correspondente à sequência informada.

---

## 📋 Alfabeto em Código Morse

| Letra | Morse | Letra | Morse |
|:-----:|:-----:|:-----:|:-----:|
| A | `.-` | N | `-.` |
| B | `-...` | O | `---` |
| C | `-.-.` | P | `.--.` |
| D | `-..` | Q | `--.-` |
| E | `.` | R | `.-.` |
| F | `..-.` | S | `...` |
| G | `--.` | T | `-` |
| H | `....` | U | `..-` |
| I | `..` | V | `...-` |
| J | `.---` | W | `.--` |
| K | `-.-` | X | `-..-` |
| L | `.-..` | Y | `-.--` |
| M | `--` | Z | `--..` |

A versão atual contempla as letras de A a Z,
não incluindo números ou sinais de pontuação.

---

## 💻 Tecnologias utilizadas

| Tecnologia | Finalidade |
|------------|------------|
| Java 25 | Linguagem configurada no projeto Maven |
| JavaFX 21.0.6 | Desenvolvimento da interface gráfica |
| Apache Maven | Gerenciamento de dependências e build |
| IntelliJ IDEA | Ambiente de desenvolvimento |
| Java Sound API | Geração e reprodução de áudio |
| Canvas | Representação gráfica da árvore |
| GraphicsContext | Desenho dos nós e das conexões |
| Thread | Execução da reprodução sonora |
| Git e GitHub | Controle de versão |

O projeto também possui dependências do JUnit 5
configuradas no Maven para suporte a testes.

---

## 🏗️ Estrutura e organização do código

A implementação principal está concentrada na
classe TreeVisualizer, que reúne a interface,
a estrutura da árvore e os métodos de áudio.

### Principais classes

| Classe | Responsabilidade |
|--------|------------------|
| TreeVisualizer | Inicialização da aplicação e interface |
| Node | Representação dos nós da árvore |
| MorseBST | Inserção, decodificação e visualização |
| HelloApplication | Classe do modelo inicial JavaFX |
| HelloController | Controlador do modelo inicial |
| Launcher | Inicialização do modelo inicial JavaFX |

As classes Node e MorseBST são classes internas
de TreeVisualizer.

### Principais métodos

| Método | Finalidade |
|--------|------------|
| insert() | Inserir um caractere na árvore |
| insertAlphabet() | Inserir as letras do alfabeto |
| decodeLetter() | Decodificar uma letra |
| decode() | Decodificar palavras e frases |
| getHeight() | Calcular a altura da árvore |
| drawTree() | Iniciar o desenho da árvore |
| drawNode() | Desenhar os nós recursivamente |
| tocarTom() | Gerar um sinal sonoro |
| reproduzirMorse() | Reproduzir uma sequência sonora |
| start() | Construir a interface JavaFX |
| main() | Inicializar a aplicação |

---

## 🔄 Fluxo de funcionamento

```text
Inicialização da aplicação
           |
           v
Construção da árvore binária
           |
           v
Inserção do alfabeto em Morse
           |
           v
Exibição da interface gráfica
           |
           v
Entrada do usuário
           |
           +----------------------+
           |                      |
           v                      v
      Decodificar          Reproduzir som
           |                      |
           v                      v
    Percorrer árvore       Gerar sinais
           |                 sonoros
           v                      |
    Exibir resultado              v
                         Atualizar interface
```

---

## 🔊 Processamento de áudio

A reprodução do Código Morse é realizada
utilizando a biblioteca Java Sound.

O programa gera ondas sonoras para representar
os pontos e traços, respeitando diferentes
durações e intervalos.

### Configurações implementadas

| Parâmetro | Valor |
|-----------|:-----:|
| Frequência sonora | 650 Hz |
| Taxa de amostragem | 44.100 Hz |
| Resolução do áudio | 16 bits |
| Canais | Mono |
| Unidade de tempo | 120 ms |
| Duração do ponto | 120 ms |
| Duração do traço | 360 ms |
| Intervalo entre sinais | 120 ms |
| Intervalo entre letras | 360 ms |
| Intervalo entre palavras | 840 ms |

A reprodução é executada em uma thread separada
para evitar o bloqueio da interface gráfica.

A atualização dos componentes JavaFX é realizada
utilizando Platform.runLater().

---

## 📂 Estrutura do repositório

```text
morse-code-binary-tree/
|
+-- .mvn/
|   +-- wrapper/
|
+-- src/
|   +-- main/
|       +-- java/
|       |   +-- br/edu/pucpr/tde03/
|       |   |   +-- TreeVisualizer.java
|       |   |   +-- HelloApplication.java
|       |   |   +-- HelloController.java
|       |   |   +-- Launcher.java
|       |   |
|       |   +-- module-info.java
|       |
|       +-- resources/
|           +-- br/edu/pucpr/tde03/
|               +-- hello-view.fxml
|
+-- .gitignore
+-- mvnw
+-- mvnw.cmd
+-- pom.xml
+-- README.md
```

---

## 🚀 Como executar o projeto

### Pré-requisitos

- JDK 25, conforme a configuração original do pom.xml.
- IntelliJ IDEA.
- Maven ou Maven Wrapper.
- Dispositivo de saída de áudio para reprodução sonora.
- Conexão com a internet para o primeiro download
  das dependências.

### 1. Obtenha o projeto

Baixe o código-fonte deste repositório utilizando
a opção Download ZIP ou clone o repositório.

### 2. Abra o projeto

1. Abra o IntelliJ IDEA.
2. Clique em Open.
3. Selecione a pasta que contém o arquivo pom.xml.
4. Importe o projeto Maven.
5. Configure um JDK compatível com o pom.xml.
6. Aguarde o carregamento das dependências.

### 3. Execute a aplicação

A classe principal do decodificador é:

```text
br.edu.pucpr.tde03.TreeVisualizer
```

Abra o arquivo TreeVisualizer.java e execute seu
método main pelo IntelliJ IDEA.

Para executar pelo Maven, é necessário que o
plugin JavaFX esteja configurado para essa classe.

Após ajustar a configuração da classe principal,
utilize no Windows:

```powershell
.\mvnw.cmd clean javafx:run
```

A aplicação não necessita de banco de dados,
XAMPP ou servidor web.

---

## 🧪 Exemplos de utilização

### Exemplo 01 — SOS

**Entrada:**

```text
... --- ...
```

**Resultado esperado:**

```text
SOS
```

### Exemplo 02 — HELLO

**Entrada:**

```text
.... . .-.. .-.. ---
```

**Resultado esperado:**

```text
HELLO
```

### Exemplo 03 — JAVA

**Entrada:**

```text
.--- .- ...- .-
```

**Resultado esperado:**

```text
JAVA
```

### Exemplo 04 — PUCPR

**Entrada:**

```text
.--. ..- -.-. .--. .-.
```

**Resultado esperado:**

```text
PUCPR
```

### Exemplo 05 — Frase

**Entrada:**

```text
--- .-.. .- / -- ..- -. -.. ---
```

**Resultado esperado:**

```text
OLA MUNDO
```

### Exemplo 06 — Sequência inválida

**Entrada:**

```text
......
```

**Resultado esperado:**

```text
?
```

Os exemplos representam os resultados esperados
de acordo com a lógica de decodificação implementada.

---

## 📊 Complexidade algorítmica

| Operação | Complexidade |
|----------|--------------|
| Inserção de uma letra | O(k) |
| Decodificação de uma letra | O(k) |
| Decodificação de uma frase | O(n) |
| Cálculo da altura da árvore | O(N) |
| Desenho da árvore | O(N) |

Onde:

- k representa a quantidade de símbolos da letra.
- n representa o comprimento da sequência de entrada.
- N representa a quantidade de nós da árvore.

A estrutura permite localizar os caracteres
percorrendo diretamente os caminhos definidos
pelos símbolos do Código Morse.

---

## 📚 Aprendizados adquiridos

- Estruturas de dados não lineares.
- Árvores binárias.
- Nós, raízes e subárvores.
- Inserção e percurso de elementos.
- Cálculo recursivo de altura.
- Programação orientada a objetos.
- Classes internas e encapsulamento.
- Recursividade.
- Manipulação de strings.
- Desenvolvimento de interfaces gráficas.
- Desenho de estruturas utilizando Canvas.
- Processamento e reprodução de áudio.
- Utilização de threads.
- Tratamento de exceções.
- Gerenciamento de dependências com Maven.
- Controle de versão com Git e GitHub.

---

## 🎓 Contexto acadêmico

| Informação | Descrição |
|------------|-----------|
| Instituição | Pontifícia Universidade Católica do Paraná |
| Escola | Escola Politécnica |
| Curso | Engenharia de Software |
| Disciplina | Resolução de Problemas Estruturados em Computação |
| Período | 4º semestre |
| Ano letivo | 2026/2 |
| Professora | Lisiane Reips |
| Carga horária | 80 horas-aula |
| Avaliação | TDE 02 — Código Morse |
| Resultado de aprendizagem | RA2 — Listas não lineares |

### Resultado de aprendizagem — RA2

Desenvolvimento de programas utilizando estruturas
de dados não lineares em diferentes contextos
computacionais, considerando sua adequação ao
problema e aos recursos disponíveis.

O projeto está relacionado ao estudo de árvores,
estruturas hierárquicas e algoritmos de manipulação
de dados.

---

## 🔮 Possíveis melhorias futuras

- Implementar a conversão de texto para Código Morse.
- Adicionar suporte a números e pontuação.
- Destacar visualmente o caminho percorrido na árvore.
- Permitir o ajuste da velocidade do áudio.
- Permitir a interrupção da reprodução sonora.
- Aprimorar a identidade visual da aplicação.
- Adicionar histórico de conversões.
- Implementar testes unitários automatizados.
- Aprimorar a validação das sequências.
- Separar as responsabilidades da interface,
  estrutura de dados e processamento de áudio
  em classes específicas.

---

## 📖 Referências

- Materiais didáticos da disciplina.
- Código-base TreeVisualizer.java disponibilizado
  na atividade acadêmica.
- [Documentação do JavaFX](https://openjfx.io/openjfx-docs/)
- [Documentação do Java](https://docs.oracle.com/en/java/)
- [Documentação do Maven](https://maven.apache.org/)

---

## 👩‍💻 Desenvolvimento

Projeto acadêmico disponibilizado no portfólio
de **Geovanna Vitória**, estudante de Engenharia
de Software.

---

## 📌 Observações

Este projeto foi desenvolvido para fins educacionais,
com o objetivo de aplicar conhecimentos de estruturas
de dados e desenvolvimento de software.

A documentação para o portfólio contou com apoio
do ChatGPT na organização visual, descrição das
funcionalidades e estruturação do README.md,
com base nos arquivos do projeto existente.

---

<p align="center">
  📡 Transformando sinais em conhecimento por meio da tecnologia.
</p>
