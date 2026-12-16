package com.crud.Factory;

import java.util.Locale;
import java.util.Optional;

public class A {

    public static void main(String[] args) {


        //Optional<Integer> op = Optional.of(null);
        //System.out.println(op.isPresent());

       /* Optional<Integer> op = Optional.ofNullable(null);
        System.out.println(op.isPresent());*/

        Optional<Integer> op = Optional.empty();
        System.out.println(op.isPresent());


    }
}
