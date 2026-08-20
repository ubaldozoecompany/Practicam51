package com.ebac.modulo49;

import java.util.List;
import java.util.stream.Stream;

public class streamsUno {
    public static void main(String[] args) {
        /*----------------------------------------------------------------------------------------------------*/
        System.out.println("----------------------------------------------------------------------------------------------------");
        Stream<String> streamEmpty = Stream.empty();
        streamEmpty.forEach(System.out::println);
        /*----------------------------------------------------------------------------------------------------*/
        System.out.println("----------------------------------------------------------------------------------------------------");
        Stream<String> streamOf = Stream.of("Amara y Atomo son los mejores perritos del mundo");
        streamOf.forEach(System.out::println);
        Stream<String> streamOfArray = Stream.of("ubaldo","zoe","company");
        streamOfArray.forEach(System.out::println);
        /*"----------------------------------------------------------------------------------------------------"*/
        System.out.println("----------------------------------------------------------------------------------------------------");
        List<Integer> numbersList = List.of(1, 2, 3, 4, 6);
        Stream<Integer> numbersListStream = numbersList.stream();
        numbersListStream.forEach(System.out::println);
        /*"----------------------------------------------------------------------------------------------------"*/
        System.out.println("----------------------------------------------------------------------------------------------------");
        Stream<Double> streamGenerate = Stream.generate(Math::random);
        streamGenerate.limit(8).forEach(System.out::println);
        /*"----------------------------------------------------------------------------------------------------"*/
        System.out.println("----------------------------------------------------------------------------------------------------");
        Stream<Integer> streamIterate = Stream.iterate(0, x -> x <= 8 , i -> i + 2);
        streamIterate.forEach(System.out::println);
    }
}
