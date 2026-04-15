# Trabalho de Teoria da Computabilidade - AV1

**Instituição:** CESUPA - Escola de Negócios, Tecnologia e Inovação (ARGO)
**Disciplina:** Teoria da Computabilidade
**Professor:** Daniel Leal Souza
**Turma:** CC5MA 
**Equipe:** Arthur Lima,  Gabriel Filgueira e Samuel Salheb

## Descrição do Projeto
Este repositório contém os códigos desenvolvidos para o Trabalho de Implementação da AV1. O objetivo do projeto é calcular a Sequência de Fibonacci ($n$-ésimo termo) através de três paradigmas de programação distintos, analisando a sua equivalência forte e fraca mediante o método da Máquina de Traços.

### Paradigmas Implementados:
1. **Programa Iterativo (Java):** Utiliza laços de repetição explícitos (`while`).
2. **Programa Recursivo (Java):** Utiliza chamadas a si mesmo com condição-base de parada.
3. **Programa Monolítico (Assembly NASM):** Escrito em linguagem de baixo nível, evidencia a lógica monolítica através do uso intensivo de desvios incondicionais e condicionais (`jmp`, `jle`, `jg`), simulando a instrução `goto`.

## Instruções de Execução

**Para executar a versão em Java:**
1. Tenha o JDK instalado.
2. Compile o arquivo: `javac Fibonacci.java`
3. Execute: `java Fibonacci`

**Para executar a versão em Assembly Monolítico:**
Recomendamos o uso do compilador online [OnlineGDB](https://www.onlinegdb.com/).
1. Selecione a linguagem `Assembly (NASM)`.
2. Cole o código fonte contido no arquivo `.asm`.
3. Clique em `Run`. O resultado será armazenado no registrador `ebx` (verificável via debug).

## Declaração de Uso de Inteligência Artificial (IA)
Em conformidade com as diretrizes da disciplina para integridade acadêmica, declaramos o uso do modelo de linguagem **Google Gemini** como ferramenta de assistência durante o desenvolvimento deste trabalho.

**Como a IA foi utilizada:**
* **Implementação e Sintaxe:** Auxílio na estruturação e conversão do código monolítico para a linguagem Assembly NASM.
* **Teoria e Modelagem:** Revisão do mapeamento das instruções das linguagens de alto e baixo nível para a notação formal do modelo abstrato computacional (Rótulos $R$ e operações).
* **Validação:** A equipe revisou, testou as lógicas geradas, executou os testes de mesa (debug) manualmente e fundamentou a interpretação das fitas de rastros geradas para garantir o total alinhamento do conteúdo gerado com a teoria lecionada em sala de aula.