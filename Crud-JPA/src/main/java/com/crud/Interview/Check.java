package com.crud.Interview;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Check {

    public static void main(String[] args) {


        // list.stream().filter(s ->s == 2).forEach(y -> System.out.println(y));

        //list.stream().map(x -> x +2).forEach(System.out::println);

        List<List<Integer>> listOfList = List.of(List.of(1, 2, 3), List.of(1, 2, 3));

        List<Stream<Integer>> map = listOfList.stream().map(List::stream).toList();

        // System.out.println(map);

        List<Integer> flatMap = listOfList.stream().flatMap(List::stream).collect(Collectors.toList());

        // System.out.println(flatMap);
        //int compare(T o1, T o2);
        List<Integer> list = List.of(10, 10, 1, 2, 3, 4, 5);
      /*  list.stream().sorted((x, y) -> y - x)
                .peek(c -> System.out.println("Before disintc " + c))
                .distinct()
                .limit(3)
                .skip(1)
                .max((x, y) -> y - x)
                .*/

                List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        int result = numbers.stream()
                .reduce(0, (a, b) -> a + b);

        System.out.println(result);


    }
}
