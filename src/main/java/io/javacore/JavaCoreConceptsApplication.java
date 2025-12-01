package io.javacore;

import io.javacore.collections.CollectionsDemo;
import io.javacore.java8.Java8FeaturesDemo;
import io.javacore.multithreading.MultithreadingDemo;

/**
 * Main Application Class - Demonstrates Java Core Concepts
 * 
 * This application covers:
 * 1. Collections Framework - List, Set, Map, Queue implementations
 * 2. Java 8 Features - Streams, Lambda, Optional, Method References
 * 3. Multithreading - Thread creation, ExecutorService, Synchronization
 */
public class JavaCoreConceptsApplication {
    
    public static void main(String[] args) {
        System.out.println("=== Java Core Concepts Demo ===\n");
        
        // 1. Collections Framework Demo
        System.out.println("1. COLLECTIONS FRAMEWORK DEMO");
        System.out.println("==============================");
        CollectionsDemo collectionsDemo = new CollectionsDemo();
        collectionsDemo.demonstrateAllCollections();
        
        // 2. Java 8 Features Demo
        System.out.println("\n2. JAVA 8 FEATURES DEMO");
        System.out.println("========================");
        Java8FeaturesDemo java8Demo = new Java8FeaturesDemo();
        java8Demo.demonstrateAllFeatures();
        
        // 3. Multithreading Demo
        System.out.println("\n3. MULTITHREADING DEMO");
        System.out.println("=======================");
        MultithreadingDemo threadingDemo = new MultithreadingDemo();
        threadingDemo.demonstrateAllConcepts();
        
        System.out.println("\n=== Demo Completed ===");
    }
}