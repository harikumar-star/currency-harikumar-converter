package com.crud.Interview;

import java.util.*;

public class CollectInterviews {

    public static void main(String[] args) {

        //find the sum  use stream way
        List<Double> list = Arrays.asList(1.0, 2.3, 3.3, 4.4);

        list.stream().sorted(Comparator.reverseOrder()).limit(3).forEach(System.out::println);


    }
}
