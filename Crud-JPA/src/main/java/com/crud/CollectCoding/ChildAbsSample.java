package com.crud.CollectCoding;

import java.io.IOException;
import java.sql.SQLException;

public class ChildAbsSample  extends  ParentAbsSamples{
    @Override
    void m1() {
        System.out.println("ChildAbsSample");
    }

    static void validateAge(int age) throws  InvalidAgeException {

        if (age < 18) {
            throw new InvalidAgeException("Age must be 18+");
        }

        System.out.println("Eligible");
    }

    public void test() throws IOException, SQLException {
      
    }
    public static void main(String[] args) {
        ParentAbsSamples p = new ChildAbsSample();
        try{
            validateAge(15);
        }catch(Exception e){
            e.printStackTrace();
        }



    }
}
