/*
Employee Management System
Use Lambda Expressions, Predicate, Function, Consumer, Supplier and Method References.

Problem statement: Create an Employee Management System that performs the following operations:
1. Store employee records.
2. Filter employees whose salary is greater than ₹40,000.
3. Convert employee names into uppercase.
4. Display employee details.
5. Supply a default employee name.
6. Display all employee names using Method Reference.
*/

import java.util.*;
import java.util.function.*;

class EmployeeManagement{

    class Employee{
        String name;
        int age;
        int salary;
        Employee(String name, int age, int salary){
            this.name = name;
            this.age = age;
            this.salary = salary;
        }

    }
    public static void main(String[] args) {
        EmployeeManagement outer = new EmployeeManagement();
        EmployeeManagement.Employee emp1 = outer.new Employee("Vaikunth", 21, 40000);
        EmployeeManagement.Employee emp2 = outer.new Employee("Nikhil", 27, 80000);
        EmployeeManagement.Employee emp3 = outer.new Employee("Kumkum", 28, 70000);
        EmployeeManagement.Employee emp4 = outer.new Employee("Sunita", 50, 30000);
        EmployeeManagement.Employee emp5 = outer.new Employee("Shyam", 55, 50000);
        // EmployeeManagement.Employee emp6 = outer.new Employee(null, 24, 35000);

        // List<Employee> employees = Arrays.asList(emp1, emp2, emp3, emp4, emp5, emp6);
        List<Employee> employees = Arrays.asList(emp1, emp2, emp3, emp4, emp5);
        System.out.println("                Records Stored!                ");

        System.out.println("---------------------------------------------------");
        System.out.println("Employees With Salary Greater than 40000/-");
        System.out.println("---------------------------------------------------");

        Predicate<Employee> greaterSalary = salary -> salary.salary>40000;
        employees.stream().filter(greaterSalary).forEach(p -> System.out.println(p.name));

        System.out.println("---------------------------------------------------");
        System.out.println("Employee Names to Upper Case!");
        System.out.println("---------------------------------------------------");

        Function<Employee,String> toUpperCase = n -> n.name.toUpperCase();
        employees.stream().map(toUpperCase).forEach(System.out::println);

        System.out.println("---------------------------------------------------");
        System.out.println("Employee Details!");
        System.out.println("---------------------------------------------------");

        Consumer<Employee> display = d -> {
            System.out.println("Name: " + d.name);
            System.out.println("Age: " + d.age);
            System.out.println("Salary: " + d.salary);
            System.out.println("---------------------------------------------------");
        };
        employees.forEach(display);

        System.out.println("---------------------------------------------------");
        System.out.println("Supply Default Employee Name!");
        System.out.println("---------------------------------------------------");

        Supplier<String> defaultName = () -> "Name Not Available";
        employees.forEach(e -> System.out.println(e.name == null ? defaultName.get() : e.name));
        
        System.out.println("---------------------------------------------------");
        System.out.println("All Employee Names Using Method Reference!");
        System.out.println("---------------------------------------------------");

        employees.stream().map(n -> n.name).forEach(System.out::println);
    }
}