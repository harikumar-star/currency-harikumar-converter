package com.crud.CollectCoding;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.*;

public class CollectCodeMain {

    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Hari", "IT", 50000),
                new Employee(2, "Kumar", "IT", 70000),
                new Employee(3, "Ravi", "HR", 40000),
                new Employee(4, "Anu", "HR", 90000),
                new Employee(5, "Arjun", "Finance", 80000),
                new Employee(6, "Bala", "Finance", 60000),
                new Employee(7, "Harish", "IT", 100000)
        );

        //Find employees whose name starts with 'H'
        List<Employee> emp = employees.stream().filter(r -> r.getName().startsWith("H")).toList();
        emp.stream().map(Employee::getName).forEach(x -> System.out.println(x));

        //Calculate Salary Sum
        double d = employees.stream().mapToDouble(x -> x.getSalary()).sum();
        System.out.println(d);

        // calculste the avh
        double avg = employees.stream().mapToDouble(Employee::getSalary).average().orElse(0);
        System.out.println(avg);

        // top 3 highest salaries
        //compaing is use to sort default is ascending based on salary
        employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed())
                .limit(3).forEach(System.out::println);

        //Sort Employees by Salary
        System.out.println("Sort Emp based on Salary");
        employees.stream().sorted(Comparator.comparing(Employee::getSalary)).forEach(System.out::println);

        System.out.println("=============================");

        //Employees Earning Above Average Salary
        double avgSal = employees.stream().mapToDouble(Employee::getSalary).average().orElse(0);
        List<Employee> empWithAvgSal = employees.stream().filter(x -> x.getSalary() > avgSal).toList();
        System.out.println("EmpwithAvgSal==========" + empWithAvgSal);

        //Group Emp by Departmen

        Map<String, List<Employee>> map =
                employees.stream().collect(Collectors.groupingBy(Employee::getDepartment));
        //System.out.println(map);

        //Find Second Highest Salary
        double secondHigh = employees.stream()
                .map(Employee::getSalary)
                .sorted(Comparator.reverseOrder())
                .distinct()
                .skip(1)
                .findFirst()
                .orElse(0.0);

        //Return Employee Instead of Salary
        Employee secondHighestEmp =
                employees.stream()
                        .sorted(
                                Comparator.comparing(Employee::getSalary)
                                        .reversed())
                        .skip(1)
                        .findFirst()
                        .orElse(null);

        //8. Highest Salary In Each Department
        Map<String, Optional<Employee>> mapSal = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.maxBy(Comparator.comparing(Employee::getSalary))));

        //Extra Questions

        //Count Employees By Department
        Map<String, Long> empCount = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));

        //department wise salary sum
        Map<String, Double> mapDep = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.summingDouble(Employee::getSalary)));

        //Employee With Highest Salary
        //Employee With Lowest Salary  - use min()

        Employee em = employees.stream()
                .max(Comparator.comparing(Employee::getSalary)).orElse(null);
        System.out.println(em);

        //Partition Employees (> 70000)
        Map<Boolean, List<Employee>> result =
                employees.stream()
                        .collect(Collectors.partitioningBy(
                                emp1 -> emp1.getSalary() > 70000
                        ));

    }
}
