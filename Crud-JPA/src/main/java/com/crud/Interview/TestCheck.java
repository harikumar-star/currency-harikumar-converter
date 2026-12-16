package com.crud.Interview;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

public class TestCheck {

    public static void main(String[] args) {


        HashMap<String, String> map = new HashMap<>();
        map.put(null, "hari");
        map.put(null, "ram");
        map.put("1", "pen");


        //System.out.println(map);

        CopyOnWriteArrayList<String> list =
                new CopyOnWriteArrayList<>();

        list.add("Apple");
        list.add("Banana");

        for (String item : list) {
            list.add("Mango");
            System.out.println(item);
        }



    }
}
