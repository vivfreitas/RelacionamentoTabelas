package org.com.programming.livros;

import org.com.programming.livros.entities.DTO.LivrosEntityDTO;
import org.com.programming.livros.entities.livrosEntity.LivrosEntity;
import org.com.programming.livros.jpa.LivrosJpa;

import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class LambdaEStreams {
    public static void main(String[] args) {
        /* Lambdar e strams são um recurso do Java 8+. É muito usado! Algumas empresas ficam presas no Java 7, mas abrenda o que está abxaixo. */

        /* Lambdas - São basicamente funções que você passa como parâmetro.*/

        /* Sem parâmetro: */
        Runnable r = () -> System.out.println("Executando.....");
        /* Com parâmetro: */
        Consumer<String> print = nome -> System.out.println(nome);

        /* Vários parấmetros: */
        BiFunction<Integer, Integer, Integer> resultado = (a, b) ->
        { int soma = a + b;
            return soma;
        };


        /* Streams - Permite processarmos coleções (listas, sets, maps) de forma como se fosse um SQL. */

        List<String> nomes = List.of("Vivian, Rarael, Vida, Manteiga de Cacau, Vanula");

        List<String> filtrados = nomes.stream()
                .filter(n -> n.startsWith("V"))
                .map(String::toUpperCase)
                .sorted()
                .toList();


        /* FILTER(PREDICATE) - Usado para obter uma lista de elementos atrávés de um filtro. */
        List<String> clientes = List.of("Vivian", "Rafael", "Marcos", "Rafaelle");

        List<String> ativos = clientes.stream()
                .filter(c-> c.startsWith("V"))
                .toList();
        System.out.println(ativos);
    }

    /* MAP(FUNCTION) -> Transformas os elementos de um tipo para o outro.
    * Muito usado para transformar entidades em DTOs. */

    /* Simulação: */
    private LivrosJpa livrosJpa;
    List<LivrosEntityDTO> livrosTrans = livrosJpa.findAll()
            .stream().map( c -> new LivrosEntityDTO(c.getNomeLivro(), c.getCategoriaLivro(), c.getIdLivro()))
            .toList();

    /* SORTED -> ORDENAR RESPOSTA.
    * Pessoa::getName é a mesma coisa que c -> c.getName. Usar a primeira forma é algo mais simplificado e simples. */

    List<LivrosEntity> ordenarDados = livrosJpa.findAll()
            .stream()
            .sorted(Comparator.comparing(LivrosEntity::getNomeLivro))
            .toList();

    /* PODEMOS INVERTER DE FORMA INVERSA. */
    List<LivrosEntity> ordernarInversamente = livrosJpa.findAll()
            .stream()
            .sorted(Comparator.comparing(LivrosEntity::getNomeLivro).reversed())
            .toList();

    /* LIMIT E SPKIP */

    /* Limit -> Igual no SQl, aqui se tivermos um volume grande, podemos limitar a quantidade de linhas que queremos. */
    List<String> frutas = List.of("Maracujá", "Maçã", "Uva", "Pera", "Banana");
    List<String> limites =
            frutas.stream()
            .limit(2)
            .toList();
    /* Resposta: [Maracujá, Maçã] */

    /* SKIPT -> Ele pula n elementos e só mostra os restantes. */
    List<String> ignorar = frutas.stream()
            .skip(3)
            .toList();
    /* Resposta: ["Pera", "Banana"]. */

    /* DISTINCT -> REMOVE ELEMENTOS IGUAIS. Um poquinho útil! Quase como SQL. */
    List<String> removendo = livrosJpa.findAll()
            .stream()
            .map(LivrosEntity::getNomeLivro)
            .distinct()
            .toList(); /* ELE RETORNA UMA LISTA DE STRING. */

    /* COLLECT -> É um dos pontos mais importantes do streams. Ele serve para juntar tudo que fazemos em streams em uma única
    * listagem concreta. Ex: */
    String livrosJuntos = livrosJpa.findAll()
            .stream()
            .map(LivrosEntity::getNomeLivro)
            .collect(Collectors.joining(", "));
    /* Saída: "Veriry, livro de dados" */

    List<String> semRepeticoes = List.of("Vivian", "Vivian", "Rafael", "Rafael");
    Set<String> repeticoes = semRepeticoes
            .stream()
            .filter(c -> c.startsWith("V"))
            .collect(Collectors.toSet());
    /* Exemplo de saída: ["Vivian] */
    /* EXISTEM VÁRIAS OUTRAS OPÇÕES DENTRO DO Collect(Collector.algumaCoisa) */

    /* COUNT() -> De acordo com uma condição, verifica a quantidade. */
    List<String> getFrutas = List.of("Maracuja", "Uva", "Maca", "Maracuja");
    long frutinhas = getFrutas.stream()
            .filter(c -> c.contains("M"))
            .count();

    /* ANYMATCH -> Retornará 'true' se pelo menos uma condição for verdadeira. */
    /*
    boolean existeInativo = clientes.stream()
    .anyMatch(c -> !c.isAtivo());


    ALLMATCH() -> Retorna 'true' se todas as condições de uma stream forem verdadeiras.
    boolean todosAtivos = clientes.stream()
    .allMatch(Cliente::isAtivo);

    NONEMATCH() -> Retorna true se nenhum elemento atende as condições.
    boolean todosAtivos = clientes.stream()
    .allMatch(Cliente::isAtivo);


    REDUCE(0 -> O reduce() pega vários elementos de uma Stream e "reduz" tudo isso a um único valor.
    Pode ser uma soma, uma multiplicação, uma string concatenada, uma média, o que você quiser.
*/
    List<Integer> numeros = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    int numerosSomados = numeros.stream()
            .reduce(0, (a, b) -> a +b);
    /* VAI RETORNAR A SOMA COMPLETA DE TODOS OS ELEMENTOS DENTRO DA LISTA. Muito útil quando se usar o filtro ou qualquer outra coisa. */




}

