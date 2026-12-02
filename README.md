# Controle de Estoque — Recuperação A3

## 1. Sobre o projeto

Este projeto foi desenvolvido para a recuperação da A3 de Algoritmos e Programação. A proposta é cadastrar três produtos e mostrar a situação do estoque de cada um.

O programa permite:

- Informar o nome e a quantidade de cada produto.
- Solicitar outra quantidade quando o valor digitado for negativo.
- Verificar quais produtos precisam de reposição.
- Somar todas as unidades cadastradas.
- Mostrar quantos produtos precisam ser repostos.

## 2. Organização dos arquivos

- **Main.java:** faz a leitura dos dados, armazena os produtos e exibe o relatório final.
- **Produto.java:** representa cada produto, com nome, quantidade, construtor e métodos de consulta.

## 3. Regras de funcionamento

Produtos com **até 2 unidades**, incluindo zero, precisam de reposição. Quando a quantidade é **maior que 2**, o estoque é considerado OK.

Uma quantidade negativa não é aceita no cadastro. Nesse caso, o programa pede outro valor até que seja informada uma quantidade válida.

## 4. Como executar

Com o JDK instalado, abra o terminal na pasta dos dois arquivos Java e compile:

```bash
javac Main.java Produto.java
```

Depois, inicie o programa:

```bash
java Main
```

## 5. Testes

Os testes registrados no trabalho verificam a regra de reposição em diferentes quantidades:

| Teste | Quantidades informadas | Resultado esperado | Resultado registrado |
| --- | --- | --- | --- |
| 1 | 2, 3 e 5 | 1 produto para reposição | 1 produto para reposição |
| 2 | 0, 1 e 2 | 3 produtos para reposição | 3 produtos para reposição |
| 3 | 3, 5 e 10 | Nenhum produto para reposição | Nenhum produto para reposição |

Também foi registrada uma execução no GitHub Codespaces com os seguintes dados:

| Produto | Quantidade | Situação |
| --- | --- | --- |
| Red Bull | 2 | Precisa de reposição |
| Picanha | 0 | Precisa de reposição |
| Whisky | 5 | Estoque OK |

Nesse exemplo, o estoque somou **7 unidades**, com **2 produtos precisando de reposição**.

## 6. Uso da inteligência artificial

A inteligência artificial foi usada como apoio para tirar dúvidas e entender as etapas do programa. As orientações foram adaptadas ao código e conferidas durante o desenvolvimento.

### Etapa 1 — Cadastro de um produto

**Dúvida:** Como ler o nome e a quantidade de um produto usando Scanner e verificar se ele precisa de reposição?

**Orientação:** Usar o Scanner para receber os dados e uma condição com `if` e `else` para analisar a quantidade.

**O que fiz:** Montei o cadastro de um produto e usei a regra de até 2 unidades para indicar reposição.

**Conferência:** Testei os valores 2 e 3 para verificar a diferença entre precisar de reposição e ter o estoque OK.

### Etapa 2 — Cadastro de três produtos

**Dúvida:** Como cadastrar três produtos sem repetir todo o código e impedir quantidades negativas?

**Orientação:** Guardar os dados em vetores, usar `for` para percorrê-los e `while` para repetir a leitura de quantidades negativas.

**O que fiz:** Usei um vetor de nomes e outro de quantidades, com laços para fazer o cadastro e apresentar os resultados.

**Conferência:** Comparei a soma das quantidades e a contagem dos produtos que precisavam de reposição.

### Etapa 3 — Classe Produto

**Dúvida:** Como organizar os dados usando uma classe no lugar dos dois vetores separados?

**Orientação:** Criar a classe `Produto` com atributos privados, construtor, getters e o método booleano `precisaReposicao()`.

**O que fiz:** Passei a armazenar os produtos em um vetor de objetos `Produto[]`. A classe ficou responsável por guardar os dados e verificar a necessidade de reposição.

**Conferência:** Na execução registrada no GitHub Codespaces, foram conferidos os nomes, as quantidades, o total de unidades e o número de produtos para reposição.

## 7. Conclusão

Com esse projeto, pratiquei leitura de dados, condições, laços de repetição, vetores e validação de quantidades. Também trabalhei com uma classe para reunir as informações de cada produto.

O apoio da inteligência artificial ajudou a esclarecer dúvidas durante as etapas. A implementação e a conferência dos resultados fizeram parte do aprendizado.
