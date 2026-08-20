package com.ebac.modulo49;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class streamsTres {
    public static void main(String[] args) {
        /*----------------------------------------------------------------------------------------------------*/
        System.out.println("-----------------------------------------------------------------------------------");
        Stream<String> countStream = Stream.of("ubaldo","atomo","mora","amara","diana","corona","gael","gernam","alexis","yuly");
        System.out.println("# Registros: " + countStream.count());

        /*----------------------------------------------------------------------------------------------------*/
        System.out.println("-----------------------------------------------------------------------------------");
        Stream<Integer> edades = Stream.of(4, 9, 11, 29, 36, 49, 52, 68, 17, 18, 31, 56, 22, 3);
        //Optional<Integer> optionalIntegerMin = edades.min(Comparator.naturalOrder());
        //System.out.println("Edad minima: " + optionalIntegerMin.orElse(1));

        /*----------------------------------------------------------------------------------------------------*/
        //Optional<Integer> optionalIntegerMax = edades.max(Comparator.naturalOrder());
        //System.out.println("Edad maxima: " + optionalIntegerMax.orElse(130));

        /*----------------------------------------------------------------------------------------------------*/
        //System.out.println(edades.findAny().orElse(1));

        /*----------------------------------------------------------------------------------------------------*/
        //System.out.println("Primera Edad: " + edades.findFirst().orElse(1));

        /*----------------------------------------------------------------------------------------------------*/
        //System.out.println("Todas las edades son mayores a 8: " + edades.allMatch(integer -> integer > 8)); //falso no todos son mayores a 8
        //System.out.println("Todas las edades son nemores a 100: " + edades.allMatch(integer -> integer < 100)); //verd todos son menores a 1o

        /*----------------------------------------------------------------------------------------------------*/
        //System.out.println("Hay edades son menores a 4: " +edades.anyMatch(x -> x < 4));

        /*----------------------------------------------------------------------------------------------------*/
        //System.out.println("Hay personas que no tenga 60 años: " +edades.noneMatch(x -> x == 60));

        /*----------------------------------------------------------------------------------------------------*/
        //Integer suma = edades.reduce(0, Integer::sum);
        //System.out.println("La suma de todas las edades es: " + suma);

        /*----------------------------------------------------------------------------------------------------*/
        /*
        List<Integer> edadesList = edades.collect(Collectors.toList());
        edadesList
                .stream()
                .sorted()
                .forEach(System.out::println);
         */


    }
}
