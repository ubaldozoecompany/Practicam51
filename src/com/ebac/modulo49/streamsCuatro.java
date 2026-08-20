package com.ebac.modulo49;

import java.util.IntSummaryStatistics;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class streamsCuatro {
    public static void main(String[] args) {
        /*----------------------------------------------------------------------------------------------------*/
        System.out.println("-----------------------------------------------------------------------------------");
        Stream<Integer> integerStream = Stream.of(1, 2, 3, 4, 5, 6);
        DoubleStream doubleStream = integerStream.mapToDouble(x -> x + 0.5 );
        doubleStream.forEach(System.out::println);
        System.out.println("-----------------------------------------------------------------------------------");
        /*----------------------------------------------------------------------------------------------------*/
        Stream<Double> stream1 = Stream.of(1.6d, 2.046d, 3.34d, 4.43d, 5.434d, 6.31d);
        LongStream longStream = stream1.mapToLong(Double::longValue);
        longStream.forEach(System.out::println);
        System.out.println("-----------------------------------------------------------------------------------");
        /*----------------------------------------------------------------------------------------------------*/
        Stream<String> stringStream = Stream.of("ubaldo", "zoe", "company" );
        IntStream intStream = stringStream.mapToInt(x -> x.length());
        intStream.forEach(System.out::println);

    }
}
