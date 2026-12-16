package com.crud.Factory;

class User {
    private final String name;
    private final int age;
    private final String email;
    private final String city;

    private User(Builder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.email = builder.email;
        this.city = builder.city;
    }

    static class Builder {
        private final String name;
        private int age;
        private String email;
        private String city;

        Builder(String name) {
            this.name = name;
        }

        Builder age(int age) {
            this.age = age;
            return this;
        }

        Builder email(String email) {
            this.email = email;
            return this;
        }

        Builder city(String city) {
            this.city = city;
            return this;
        }

        User build() {
            return new User(this);
        }
    }
}