# Sistema de Gerenciamento de Notas em Java

Este projeto é um **sistema de gerenciamento de notas de estudantes**, desenvolvido em Java como projeto final de curso.  
O objetivo é praticar os principais conceitos estudados: variáveis, estruturas de decisão, laços de repetição, arrays, métodos, classes, orientação a objetos e manipulação de arquivos texto.

---

## Funcionalidades

- Cadastro de estudantes
- Registro de múltiplas notas por aluno
- Cálculo automático da média
- Definição da situação do aluno:
    - Aprovado (média ≥ 7.0)
    - Recuperação (5.0 ≤ média < 7.0)
    - Reprovado (média < 5.0)
- Listagem de alunos com:
    - Nome
    - Notas
    - Média
    - Situação
- Salvamento dos dados em arquivo texto
- Leitura dos dados a partir de arquivo texto
- Menu interativo via console

---

## Estrutura do Projeto

O projeto está organizado em três classes principais:

### `Aluno`

Responsável por representar um estudante.

**Principais atributos:**
- `String nome`
- `double[] notas`
- `double media`
- `String situacao`

**Principais métodos:**
- `calcularMedia()` – calcula a média das notas
- `definirSituacao()` – define se o aluno está Aprovado, em Recuperação ou Reprovado
- `toLinhaArquivo()` – retorna o aluno em formato de linha para salvar no arquivo texto
- `toString()` – formata os dados do aluno para exibição no console

---

### `GerenciadorAlunos`

Responsável por gerenciar a lista de alunos e a persistência em arquivo.

**Principais responsabilidades:**
- Armazenar os alunos em um array
- Adicionar novos alunos
- Listar alunos cadastrados
- Salvar dados em arquivo texto
- Carregar dados a partir de arquivo texto

**Principais métodos:**
- `adicionarAluno(Aluno aluno)`
- `listarAlunos()`
- `salvarEmArquivo()`
- `carregarDoArquivo()`

---

### `Main`

Contém o método `main` e o **menu principal** do sistema.

**Funcionalidades do menu:**
- `1` – Cadastrar aluno
- `2` – Listar alunos
- `3` – Salvar alunos em arquivo
- `4` – Carregar alunos do arquivo
- `0` – Sair

Utiliza:
- `Scanner` para leitura via console
- Laço `do-while` para manter o sistema em execução
- `switch` para tratar as opções do menu

---

## Tecnologias Utilizadas

- Linguagem: **Java**
- Versão sugerida: **Java 8+**
- Entrada/saída via **console**
- Manipulação de arquivos texto com:
    - `File`
    - `FileWriter`
    - `PrintWriter`
    - `Scanner`

---

## Formato do Arquivo de Dados

Os dados são salvos em um arquivo texto (ex: `alunos.txt`).  
Cada linha representa um aluno, no formato:

```text
Nome;nota1;nota2;nota3;...
```

**Exemplo:**

```text
Marcos;7.0;8.5;6.0
Ana;9.0;8.0;10.0
João;5.0;4.5;6.0
```

Ao carregar o arquivo, o programa:
- Lê cada linha
- Separa os campos usando `split(";")`
- Converte as notas de `String` para `double`
- Cria objetos `Aluno` e adiciona ao gerenciador

---

## Conceitos de Java Aplicados

Este projeto foi desenvolvido para integrar diversos conteúdos do curso, incluindo:

- Tipos primitivos (`int`, `double`, `boolean`)
- Strings e manipulação de texto
- Arrays unidimensionais
- Estruturas de decisão:
    - `if`, `else if`, `else`
    - `switch`
- Estruturas de repetição:
    - `for`
    - `for-each`
    - `do-while`
- Métodos:
    - Com e sem retorno
    - Com parâmetros
    - Métodos `static` e de instância
- Classes e objetos (orientação a objetos)
- Encapsulamento (atributos privados, getters)
- Sobrescrita de `toString()`
- Leitura e escrita em arquivos texto

---

## Vídeo de Apresentação

Este projeto faz parte de uma atividade avaliativa em que o código é explicado em vídeo.  
No vídeo, são apresentados:
- Tema e objetivo do sistema
- Organização do código
- Demonstração do funcionamento
- Principais conceitos de Java utilizados
- Recursos adicionais pesquisados (documentação, materiais online, ferramentas de IA)

_Link para o vídeo (YouTube):_  

[Sistema de Gerenciamento de Notas em Java | Projeto Final com Arrays e Arquivos](https://youtu.be/8bMAV1CKxJg)

---

## Possíveis Melhorias Futuras

Algumas ideias para evolução do projeto:

- Permitir remover ou editar alunos
- Validar melhor as entradas (ex.: impedir notas negativas)
- Criar uma interface gráfica com JavaFX ou Swing

---

## 👩‍💻 Autora

Projeto desenvolvido por **[Wanessa Santos](https://linktr.ee/wanessasantos360)** como parte da conclusão do curso de Java.  
Este repositório pode ser utilizado para estudo, adaptação e evolução do código.