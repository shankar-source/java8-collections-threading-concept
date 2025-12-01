package io.javacore.collections;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * Collections Framework Demonstration
 * 
 * Covers all major collection interfaces and implementations:
 * - List: ArrayList, LinkedList, Vector
 * - Set: HashSet, LinkedHashSet, TreeSet
 * - Map: HashMap, LinkedHashMap, TreeMap, ConcurrentHashMap
 * - Queue: ArrayDeque, PriorityQueue, LinkedBlockingQueue
 */
public class CollectionsDemo {
    
    public void demonstrateAllCollections() {
        demonstrateList();
        demonstrateSet();
        demonstrateMap();
        demonstrateQueue();
    }
    
    /**
     * LIST INTERFACE DEMONSTRATION
     * - Ordered collection (sequence)
     * - Allows duplicate elements
     * - Indexed access to elements
     */
    private void demonstrateList() {
        System.out.println("--- LIST INTERFACE ---");
        
        // ArrayList - Resizable array implementation
        // Best for: Random access, frequent reads
        List<String> arrayList = new ArrayList<>();
        arrayList.add("Java");
        arrayList.add("Python");
        arrayList.add("JavaScript");
        arrayList.add("Java"); // Duplicates allowed
        System.out.println("ArrayList: " + arrayList);
        System.out.println("Element at index 1: " + arrayList.get(1));
        
        // LinkedList - Doubly-linked list implementation
        // Best for: Frequent insertions/deletions at beginning/middle
        List<Integer> linkedList = new LinkedList<>();
        linkedList.add(10);
        linkedList.add(20);
        linkedList.add(0, 5); // Insert at beginning
        System.out.println("LinkedList: " + linkedList);
        
        // Vector - Synchronized resizable array (legacy, thread-safe)
        Vector<String> vector = new Vector<>();
        vector.add("Thread");
        vector.add("Safe");
        System.out.println("Vector: " + vector);
        
        // List operations
        Collections.sort(arrayList); // Sorting
        System.out.println("Sorted ArrayList: " + arrayList);
        System.out.println();
    }
    
    /**
     * SET INTERFACE DEMONSTRATION
     * - No duplicate elements
     * - Mathematical set abstraction
     */
    private void demonstrateSet() {
        System.out.println("--- SET INTERFACE ---");
        
        // HashSet - Hash table implementation
        // Best for: Fast lookups, no ordering needed
        Set<String> hashSet = new HashSet<>();
        hashSet.add("Apple");
        hashSet.add("Banana");
        hashSet.add("Apple"); // Duplicate ignored
        System.out.println("HashSet: " + hashSet);
        
        // LinkedHashSet - Hash table + linked list (maintains insertion order)
        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("First");
        linkedHashSet.add("Second");
        linkedHashSet.add("Third");
        System.out.println("LinkedHashSet: " + linkedHashSet);
        
        // TreeSet - Red-Black tree implementation (sorted)
        // Best for: Sorted unique elements
        Set<Integer> treeSet = new TreeSet<>();
        treeSet.add(30);
        treeSet.add(10);
        treeSet.add(20);
        System.out.println("TreeSet (sorted): " + treeSet);
        
        // Set operations
        Set<String> set1 = new HashSet<>(Arrays.asList("A", "B", "C"));
        Set<String> set2 = new HashSet<>(Arrays.asList("B", "C", "D"));
        
        Set<String> union = new HashSet<>(set1);
        union.addAll(set2); // Union
        System.out.println("Union: " + union);
        
        Set<String> intersection = new HashSet<>(set1);
        intersection.retainAll(set2); // Intersection
        System.out.println("Intersection: " + intersection);
        System.out.println();
    }
    
    /**
     * MAP INTERFACE DEMONSTRATION
     * - Key-value pairs
     * - No duplicate keys
     */
    private void demonstrateMap() {
        System.out.println("--- MAP INTERFACE ---");
        
        // HashMap - Hash table implementation
        // Best for: Fast key-based access
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("Java", 25);
        hashMap.put("Python", 30);
        hashMap.put("JavaScript", 28);
        System.out.println("HashMap: " + hashMap);
        System.out.println("Java experience: " + hashMap.get("Java") + " years");
        
        // LinkedHashMap - Hash table + linked list (maintains insertion order)
        Map<String, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("Name", "John");
        linkedHashMap.put("Age", "30");
        linkedHashMap.put("City", "New York");
        System.out.println("LinkedHashMap: " + linkedHashMap);
        
        // TreeMap - Red-Black tree implementation (sorted by keys)
        Map<String, Double> treeMap = new TreeMap<>();
        treeMap.put("Zebra", 95.5);
        treeMap.put("Apple", 85.0);
        treeMap.put("Mango", 90.0);
        System.out.println("TreeMap (sorted by keys): " + treeMap);
        
        // ConcurrentHashMap - Thread-safe hash map
        Map<String, Integer> concurrentMap = new ConcurrentHashMap<>();
        concurrentMap.put("Thread1", 100);
        concurrentMap.put("Thread2", 200);
        System.out.println("ConcurrentHashMap: " + concurrentMap);
        
        // Map operations
        System.out.println("Keys: " + hashMap.keySet());
        System.out.println("Values: " + hashMap.values());
        System.out.println("Entries: " + hashMap.entrySet());
        System.out.println();
    }
    
    /**
     * QUEUE INTERFACE DEMONSTRATION
     * - FIFO (First In, First Out) principle
     * - Elements added at rear, removed from front
     */
    private void demonstrateQueue() {
        System.out.println("--- QUEUE INTERFACE ---");
        
        // ArrayDeque - Resizable array implementation of Deque
        // Best for: General-purpose queue/deque operations
        Queue<String> arrayDeque = new ArrayDeque<>();
        arrayDeque.offer("First");  // Add to rear
        arrayDeque.offer("Second");
        arrayDeque.offer("Third");
        System.out.println("ArrayDeque: " + arrayDeque);
        System.out.println("Poll (remove from front): " + arrayDeque.poll());
        System.out.println("After poll: " + arrayDeque);
        
        // PriorityQueue - Heap-based priority queue
        // Elements are ordered according to natural ordering or Comparator
        Queue<Integer> priorityQueue = new PriorityQueue<>();
        priorityQueue.offer(30);
        priorityQueue.offer(10);
        priorityQueue.offer(20);
        System.out.println("PriorityQueue: " + priorityQueue);
        System.out.println("Poll (smallest first): " + priorityQueue.poll());
        
        // LinkedBlockingQueue - Thread-safe blocking queue
        Queue<String> blockingQueue = new LinkedBlockingQueue<>();
        blockingQueue.offer("Task1");
        blockingQueue.offer("Task2");
        System.out.println("LinkedBlockingQueue: " + blockingQueue);
        
        // Deque operations (Double-ended queue)
        Deque<String> deque = new ArrayDeque<>();
        deque.addFirst("Front");
        deque.addLast("Back");
        deque.addFirst("NewFront");
        System.out.println("Deque: " + deque);
        System.out.println("Remove first: " + deque.removeFirst());
        System.out.println("Remove last: " + deque.removeLast());
        System.out.println();
    }
}