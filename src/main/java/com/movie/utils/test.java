package com.movie.utils;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class test {
    class User{
        private String name;
        private Integer age;
        private List<String> phoneNumbers;

        public User(String name, Integer age, List<String> phoneNumbers) {
            this.name = name;
            this.age = age;
            this.phoneNumbers = phoneNumbers;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getAge() {
            return age;
        }

        public void setAge(Integer age) {
            this.age = age;
        }

        public List<String> getPhoneNumbers() {
            return phoneNumbers;
        }

        public void setPhoneNumbers(List<String> phoneNumbers) {
            this.phoneNumbers = phoneNumbers;
        }

        @Override
        public String toString() {
            return "User{" +
                    "name='" + name + '\'' +
                    ", age='" + age + '\'' +
                    ", phoneNumbers=" + phoneNumbers +
                    '}';
        }
    }

    public void main(String[] args) {
        List<String> names = Arrays.asList("123","tom");
        List<User> users = Arrays.asList(
                new User("Tom", 20, Arrays.asList("1", "2")),
                new User("Grace", 20, Arrays.asList("1", "2")),
                new User("Mary", 20, Arrays.asList("1", "2"))
                );
        for (String name : names) {
            if (!name.equals("Tom")) {
                System.out.println(name);
            }
        }
        names.stream()
                .filter(name -> !name.equals("Tom"))
                .forEach(name -> System.out.println(name));

        names.stream()
                .filter(new Predicate<String>() {
                    @Override
                    public boolean test(String name) {
                        return !name.equals("Tom");
                    }
                }).forEach(name -> System.out.println(name));

        names.stream()
                .filter(test::isNotSam)
//                .map(User::new)
                .collect(Collectors.toList())
                .forEach(name -> System.out.println(name));

    }

    private static boolean isNotSam(String name) {
        return !name.equals("Tom");
    }


}
