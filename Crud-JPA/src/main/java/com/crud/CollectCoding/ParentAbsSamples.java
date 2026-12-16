package com.crud.CollectCoding;

public abstract class ParentAbsSamples {

    abstract void m1();

    ParentAbsSamples() {

    }

    int a = 10;

    void m2() {
        System.out.println("ParentAbsSample");
    }

   static int b = 10;

    static void callStatic()
    {
        System.out.println("Static");
    }

}
