package io.javacore.java8;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Java 8 Features Demonstration
 * 
 * Covers major Java 8 enhancements:
 * - Lambda Expressions
 * - Functional Interfaces
 * - Stream API
 * - Optional Class
 * - Method References
 * - Default Methods in Interfaces
 * - Date/Time API
 */
public class
Java8FeaturesDemo {
    
    // Sample data for demonstrations
    private List<Employee> employees = Arrays.asList(
        new Employee("John", 30, 50000, "IT"),
        new Employee("Jane", 25, 60000, "HR"),
        new Employee("Bob", 35, 70000, "IT"),
        new Employee("Alice", 28, 55000, "Finance"),
        new Employee("Charlie", 32, 65000, "IT")
    );
    
    public void demonstrateAllFeatures() {
        demonstrateLambdaExpressions();
        demonstrateFunctionalInterfaces();
        demonstrateStreamAPI();
        demonstrateOptional();
        demonstrateMethodReferences();
        demonstrateDefaultMethods();
        demonstrateDateTimeAPI();
    }
    
    /**
     * LAMBDA EXPRESSIONS DEMONSTRATION
     * - Concise way to represent anonymous functions
     * - Syntax: (parameters) -> expression or (parameters) -> { statements }
     */
    private void demonstrateLambdaExpressions() {
        System.out.println("--- LAMBDA EXPRESSIONS ---");
        
        // Traditional anonymous class vs Lambda
        List<String> names = Arrays.asList("John", "Jane", "Bob", "Alice");
        
        // Old way - Anonymous class
        Collections.sort(names, new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                return a.compareTo(b);
            }
        });
        
        // Lambda way - Much cleaner
        Collections.sort(names, (a, b) -> a.compareTo(b));
        // Even shorter with method reference
        Collections.sort(names, String::compareTo);
        
        System.out.println("Sorted names: " + names);
        
        // Lambda with different parameter counts
        Runnable task = () -> System.out.println("Lambda with no parameters");
        task.run();
        
        Function<String, Integer> stringLength = s -> s.length();
        System.out.println("Length of 'Hello': " + stringLength.apply("Hello"));
        
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        System.out.println("5 + 3 = " + add.apply(5, 3));
        
        // Lambda with multiple statements
        Consumer<String> printer = message -> {
            System.out.println("Processing: " + message);
            System.out.println("Message length: " + message.length());
        };
        printer.accept("Lambda Demo");
        System.out.println();
    }
    
    /**
     * FUNCTIONAL INTERFACES DEMONSTRATION
     * - Interface with exactly one abstract method
     * - Can be used with lambda expressions
     * - @FunctionalInterface annotation (optional but recommended)
     */
    private void demonstrateFunctionalInterfaces() {
        System.out.println("--- FUNCTIONAL INTERFACES ---");
        
        // Predicate<T> - Takes one argument, returns boolean
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println("Is 4 even? " + isEven.test(4));
        
        // Function<T, R> - Takes one argument, returns result
        Function<String, String> toUpperCase = String::toUpperCase;
        System.out.println("Uppercase: " + toUpperCase.apply("hello"));
        
        // Consumer<T> - Takes one argument, returns nothing
        Consumer<String> logger = message -> System.out.println("LOG: " + message);
        logger.accept("Application started");
        
        // Supplier<T> - Takes no arguments, returns result
        Supplier<LocalDateTime> currentTime = LocalDateTime::now;
        System.out.println("Current time: " + currentTime.get());
        
        // BiPredicate, BiFunction, BiConsumer for two arguments
        BiPredicate<String, String> areEqual = String::equals;
        System.out.println("Are 'test' and 'test' equal? " + areEqual.test("test", "test"));
        
        // Custom functional interface
        MathOperation multiply = (a, b) -> a * b;
        System.out.println("3 * 4 = " + multiply.operate(3, 4));
        System.out.println();
    }
    
    /**
     * STREAM API DEMONSTRATION
     * - Functional-style operations on collections
     * - Intermediate operations: filter, map, sorted, distinct
     * - Terminal operations: collect, forEach, reduce, count
     */
    private void demonstrateStreamAPI() {
        System.out.println("--- STREAM API ---");
        
        // Basic stream operations
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // Filter even numbers and collect to list
        List<Integer> evenNumbers = numbers.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());
        System.out.println("Even numbers: " + evenNumbers);
        
        // Map operation - transform elements
        List<Integer> squares = numbers.stream()
            .map(n -> n * n)
            .collect(Collectors.toList());
        System.out.println("Squares: " + squares);
        
        // Complex stream pipeline with employees
        System.out.println("\nEmployee Stream Operations:");
        
        // Find IT employees with salary > 55000
        List<Employee> highPaidITEmployees = employees.stream()
            .filter(emp -> "IT".equals(emp.getDepartment()))
            .filter(emp -> emp.getSalary() > 55000)
            .collect(Collectors.toList());
        System.out.println("High-paid IT employees: " + highPaidITEmployees);
        
        // Get average salary by department
        Map<String, Double> avgSalaryByDept = employees.stream()
            .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.averagingDouble(Employee::getSalary)
            ));
        System.out.println("Average salary by department: " + avgSalaryByDept);
        
        // Find oldest employee
        Optional<Employee> oldestEmployee = employees.stream()
            .max(Comparator.comparing(Employee::getAge));
        oldestEmployee.ifPresent(emp -> 
            System.out.println("Oldest employee: " + emp.getName() + " (" + emp.getAge() + ")"));
        
        // Parallel stream for performance
        long count = IntStream.range(1, 1000000)
            .parallel()
            .filter(n -> n % 2 == 0)
            .count();
        System.out.println("Even numbers count (parallel): " + count);
        
        // Stream creation methods
        Stream<String> streamFromArray = Stream.of("A", "B", "C");
        Stream<Integer> infiniteStream = Stream.iterate(0, n -> n + 2).limit(5);
        System.out.println("Infinite stream (first 5 even): " + 
            infiniteStream.collect(Collectors.toList()));
        System.out.println();
    }
    
    /**
     * OPTIONAL CLASS DEMONSTRATION
     * - Container that may or may not contain a value
     * - Helps avoid NullPointerException
     * - Encourages better null handling
     */
    private void demonstrateOptional() {
        System.out.println("--- OPTIONAL CLASS ---");
        
        // Creating Optional instances
        Optional<String> nonEmpty = Optional.of("Hello");
        Optional<String> empty = Optional.empty();
        Optional<String> nullable = Optional.ofNullable(null);
        
        // Checking if value is present
        System.out.println("Non-empty present: " + nonEmpty.isPresent());
        System.out.println("Empty present: " + empty.isPresent());
        
        // Getting values safely
        System.out.println("Value: " + nonEmpty.orElse("Default"));
        System.out.println("Empty value: " + empty.orElse("Default"));
        
        // Using ifPresent
        nonEmpty.ifPresent(value -> System.out.println("Processing: " + value));
        
        // Chaining operations
        Optional<String> result = Optional.of("  hello world  ")
            .filter(s -> s.length() > 5)
            .map(String::trim)
            .map(String::toUpperCase);
        System.out.println("Chained result: " + result.orElse("Not found"));
        
        // Finding employee by name
        Optional<Employee> foundEmployee = employees.stream()
            .filter(emp -> "John".equals(emp.getName()))
            .findFirst();
        
        foundEmployee.ifPresentOrElse(
            emp -> System.out.println("Found: " + emp),
            () -> System.out.println("Employee not found")
        );
        System.out.println();
    }
    
    /**
     * METHOD REFERENCES DEMONSTRATION
     * - Shorthand for lambda expressions
     * - Four types: Static, Instance, Constructor, Arbitrary object
     */
    private void demonstrateMethodReferences() {
        System.out.println("--- METHOD REFERENCES ---");
        
        List<String> words = Arrays.asList("apple", "banana", "cherry");
        
        // Static method reference
        words.stream()
            .map(String::toUpperCase) // Same as s -> String.toUpperCase(s)
            .forEach(System.out::println); // Same as s -> System.out.println(s)
        
        // Instance method reference
        String prefix = "Fruit: ";
        words.stream()
            .map(prefix::concat) // Same as s -> prefix.concat(s)
            .forEach(System.out::println);
        
        // Constructor reference
        List<Integer> lengths = words.stream()
            .map(String::length)
            .collect(Collectors.toList());
        System.out.println("Word lengths: " + lengths);
        
        // Method reference with custom class
        employees.stream()
            .map(Employee::getName) // Same as emp -> emp.getName()
            .sorted(String::compareTo)
            .forEach(System.out::println);
        System.out.println();
    }
    
    /**
     * DEFAULT METHODS DEMONSTRATION
     * - Methods with implementation in interfaces
     * - Allows interface evolution without breaking existing implementations
     */
    private void demonstrateDefaultMethods() {
        System.out.println("--- DEFAULT METHODS ---");
        
        // Using interface with default method
        Calculator calc = new BasicCalculator();
        System.out.println("Add: " + calc.add(5, 3));
        System.out.println("Multiply (default): " + calc.multiply(5, 3));
        System.out.println("Power (default): " + calc.power(2, 3));
        System.out.println();
    }
    
    /**
     * DATE/TIME API DEMONSTRATION
     * - New java.time package (JSR-310)
     * - Immutable and thread-safe
     * - Better API design than old Date/Calendar
     */
    private void demonstrateDateTimeAPI() {
        System.out.println("--- DATE/TIME API ---");
        
        // Current date and time
        LocalDate today = LocalDate.now();
        LocalDateTime now = LocalDateTime.now();
        System.out.println("Today: " + today);
        System.out.println("Now: " + now);
        
        // Creating specific dates
        LocalDate birthday = LocalDate.of(1990, 5, 15);
        System.out.println("Birthday: " + birthday);
        
        // Date calculations
        LocalDate nextWeek = today.plusWeeks(1);
        LocalDate lastMonth = today.minusMonths(1);
        System.out.println("Next week: " + nextWeek);
        System.out.println("Last month: " + lastMonth);
        
        // Formatting
        System.out.println("Formatted date: " + today.toString());
        System.out.println();
    }
    
    // Custom functional interface
    @FunctionalInterface
    interface MathOperation {
        int operate(int a, int b);
    }
    
    // Interface with default methods
    interface Calculator {
        int add(int a, int b);
        
        // Default method - can be overridden
        default int multiply(int a, int b) {
            return a * b;
        }
        
        // Default method using other methods
        default int power(int base, int exponent) {
            int result = 1;
            for (int i = 0; i < exponent; i++) {
                result = multiply(result, base);
            }
            return result;
        }
    }
    
    // Implementation of Calculator interface
    static class BasicCalculator implements Calculator {
        @Override
        public int add(int a, int b) {
            return a + b;
        }
    }
    
    // Employee class for demonstrations
    static class Employee {
        private String name;
        private int age;
        private double salary;
        private String department;
        
        public Employee(String name, int age, double salary, String department) {
            this.name = name;
            this.age = age;
            this.salary = salary;
            this.department = department;
        }
        
        // Getters
        public String getName() { return name; }
        public int getAge() { return age; }
        public double getSalary() { return salary; }
        public String getDepartment() { return department; }
        
        @Override
        public String toString() {
            return String.format("%s (%d, $%.0f, %s)", name, age, salary, department);
        }
    }
}