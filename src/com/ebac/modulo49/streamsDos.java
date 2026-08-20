package com.ebac.modulo49;


import java.util.Random;
import java.util.stream.Stream;

public class streamsDos {
    public static void main(String[] args) {
        /*----------------------------------------------------------------------------------------------------*/
        System.out.println("-----------------------------------------------------------------------------------");
        Stream<Integer> edadesFilter = Stream.of(4, 9, 11, 29, 36, 49, 52, 68, 17, 18, 31, 56, 22);
        edadesFilter
                .filter(x -> x >= 18 && x <= 29)
                .forEach(System.out::println);
        /*----------------------------------------------------------------------------------------------------*/
        System.out.println("-----------------------------------------------------------------------------------");
        Stream<Integer> edadesDistinct =  Stream.of(52, 4, 9, 9, 11, 11, 29, 36, 49, 52, 68, 17, 18, 31, 56, 22);
        edadesDistinct
                .distinct()
                .sorted()
                .forEach(System.out::println);
        /*----------------------------------------------------------------------------------------------------*/
        System.out.println("-----------------------------------------------------------------------------------");
        Stream<Double> limitStream = Stream.generate(Math::random);
        limitStream
                .limit(10)
                .skip(1)
                .forEach(System.out::println);
        /*----------------------------------------------------------------------------------------------------*/
        System.out.println("-----------------------------------------------------------------------------------");
        Stream<Double> limitStream2 = Stream.generate(Math::random);
        limitStream2
                .limit(2)
                .peek(n -> System.out.println("Generado: " + n))
                .map(n -> n * 10)
                .peek(n -> System.out.println("Multiplicado x10: " + n))
                .forEach(n -> System.out.println("Resultado final: " + n));
        /*----------------------------------------------------------------------------------------------------*/
        System.out.println("-----------------------------------------------------------------------------------");
        Stream<String> mapStrings = Stream.of("ubaldo","atomo","mora","amara","diana","corona","gael","gernam","alexis","yuly");
        mapStrings
                .map(String::toUpperCase)
                .filter(s -> s.startsWith("A"))
                .sorted()
                .forEach(System.out::println);
    }
}
