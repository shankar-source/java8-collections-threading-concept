package io.javacore.multithreading;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Multithreading Concepts Demonstration
 * 
 * Covers comprehensive threading concepts:
 * - Thread Creation (Thread class, Runnable interface)
 * - Thread Lifecycle and States
 * - Synchronization (synchronized keyword, locks)
 * - ExecutorService and Thread Pools
 * - CompletableFuture for Asynchronous Programming
 * - Thread-Safe Collections
 * - Atomic Variables
 * - Producer-Consumer Pattern
 */
public class MultithreadingDemo {
    
    // Shared resources for synchronization demos
    private int counter = 0;
    private final Object lock = new Object();
    private final AtomicInteger atomicCounter = new AtomicInteger(0);
    private final Lock reentrantLock = new ReentrantLock();
    
    public void demonstrateAllConcepts() {
        demonstrateThreadCreation();
        demonstrateSynchronization();
        demonstrateExecutorService();
        demonstrateCompletableFuture();
        demonstrateThreadSafeCollections();
        demonstrateAtomicVariables();
        demonstrateProducerConsumer();
    }
    
    /**
     * THREAD CREATION DEMONSTRATION
     * - Extending Thread class
     * - Implementing Runnable interface
     * - Using Lambda expressions with Runnable
     */
    private void demonstrateThreadCreation() {
        System.out.println("--- THREAD CREATION ---");
        
        // Method 1: Extending Thread class
        Thread thread1 = new CustomThread("Thread-1");
        thread1.start();
        
        // Method 2: Implementing Runnable interface
        Thread thread2 = new Thread(new CustomRunnable("Thread-2"));
        thread2.start();
        
        // Method 3: Using Lambda expression (Java 8+)
        Thread thread3 = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Lambda Thread: " + i);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        thread3.start();
        
        // Wait for threads to complete
        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("All threads completed\n");
    }
    
    /**
     * SYNCHRONIZATION DEMONSTRATION
     * - synchronized keyword
     * - synchronized blocks
     * - ReentrantLock
     * - ReadWriteLock
     */
    private void demonstrateSynchronization() {
        System.out.println("--- SYNCHRONIZATION ---");
        
        // Problem: Race condition without synchronization
        System.out.println("Without synchronization:");
        counter = 0;
        Thread[] threads = new Thread[5];
        
        for (int i = 0; i < 5; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    counter++; // Race condition!
                }
            });
            threads[i].start();
        }
        
        // Wait for all threads
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("Counter without sync: " + counter + " (should be 5000)");
        
        // Solution 1: synchronized method
        System.out.println("\nWith synchronized method:");
        SynchronizedCounter syncCounter = new SynchronizedCounter();
        
        for (int i = 0; i < 5; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    syncCounter.increment();
                }
            });
            threads[i].start();
        }
        
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("Synchronized counter: " + syncCounter.getCount());
        
        // Solution 2: ReentrantLock
        System.out.println("\nWith ReentrantLock:");
        LockBasedCounter lockCounter = new LockBasedCounter();
        
        for (int i = 0; i < 5; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    lockCounter.increment();
                }
            });
            threads[i].start();
        }
        
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("Lock-based counter: " + lockCounter.getCount());
        
        // ReadWriteLock demonstration
        demonstrateReadWriteLock();
        System.out.println();
    }
    
    /**
     * EXECUTOR SERVICE DEMONSTRATION
     * - Thread pools for better resource management
     * - Different types of executors
     * - Future and Callable
     */
    private void demonstrateExecutorService() {
        System.out.println("--- EXECUTOR SERVICE ---");
        
        // Fixed thread pool
        ExecutorService fixedPool = Executors.newFixedThreadPool(3);
        System.out.println("Fixed Thread Pool (3 threads):");
        
        for (int i = 1; i <= 5; i++) {
            final int taskId = i;
            fixedPool.submit(() -> {
                System.out.println("Task " + taskId + " executed by " + 
                    Thread.currentThread().getName());
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
        
        // Cached thread pool
        ExecutorService cachedPool = Executors.newCachedThreadPool();
        System.out.println("\nCached Thread Pool:");
        
        for (int i = 1; i <= 3; i++) {
            final int taskId = i;
            cachedPool.submit(() -> {
                System.out.println("Cached task " + taskId + " by " + 
                    Thread.currentThread().getName());
            });
        }
        
        // Single thread executor
        ExecutorService singleExecutor = Executors.newSingleThreadExecutor();
        System.out.println("\nSingle Thread Executor:");
        
        for (int i = 1; i <= 3; i++) {
            final int taskId = i;
            singleExecutor.submit(() -> {
                System.out.println("Single task " + taskId + " by " + 
                    Thread.currentThread().getName());
            });
        }
        
        // Scheduled executor
        ScheduledExecutorService scheduledExecutor = Executors.newScheduledThreadPool(2);
        System.out.println("\nScheduled Executor:");
        
        // Schedule task with delay
        scheduledExecutor.schedule(() -> {
            System.out.println("Delayed task executed after 1 second");
        }, 1, TimeUnit.SECONDS);
        
        // Schedule recurring task
        ScheduledFuture<?> recurringTask = scheduledExecutor.scheduleAtFixedRate(() -> {
            System.out.println("Recurring task: " + System.currentTimeMillis());
        }, 0, 500, TimeUnit.MILLISECONDS);
        
        // Cancel recurring task after 3 seconds
        scheduledExecutor.schedule(() -> {
            recurringTask.cancel(false);
            System.out.println("Recurring task cancelled");
        }, 3, TimeUnit.SECONDS);
        
        // Future and Callable demonstration
        demonstrateFutureAndCallable(fixedPool);
        
        // Shutdown executors
        shutdownExecutor(fixedPool, "Fixed Pool");
        shutdownExecutor(cachedPool, "Cached Pool");
        shutdownExecutor(singleExecutor, "Single Executor");
        shutdownExecutor(scheduledExecutor, "Scheduled Executor");
        System.out.println();
    }
    
    /**
     * COMPLETABLE FUTURE DEMONSTRATION
     * - Asynchronous programming
     * - Chaining operations
     * - Combining multiple futures
     */
    private void demonstrateCompletableFuture() {
        System.out.println("--- COMPLETABLE FUTURE ---");
        
        // Simple async computation
        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Hello";
        });
        
        CompletableFuture<String> future2 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(800);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "World";
        });
        
        // Combining futures
        CompletableFuture<String> combined = future1.thenCombine(future2, 
            (s1, s2) -> s1 + " " + s2);
        
        try {
            System.out.println("Combined result: " + combined.get());
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
        
        // Chaining operations
        CompletableFuture<Integer> chainedFuture = CompletableFuture
            .supplyAsync(() -> "42")
            .thenApply(Integer::parseInt)
            .thenApply(n -> n * 2)
            .thenApply(n -> n + 10);
        
        try {
            System.out.println("Chained result: " + chainedFuture.get());
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
        
        // Async chaining
        CompletableFuture<String> asyncChain = CompletableFuture
            .supplyAsync(() -> "Processing")
            .thenComposeAsync(s -> CompletableFuture.supplyAsync(() -> s + " Complete"));
        
        try {
            System.out.println("Async chain: " + asyncChain.get());
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
        
        // Exception handling
        CompletableFuture<String> exceptionFuture = CompletableFuture
            .supplyAsync(() -> {
                if (Math.random() > 0.5) {
                    throw new RuntimeException("Random error");
                }
                return "Success";
            })
            .exceptionally(throwable -> "Error handled: " + throwable.getMessage());
        
        try {
            System.out.println("Exception handling: " + exceptionFuture.get());
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * THREAD-SAFE COLLECTIONS DEMONSTRATION
     * - Collections.synchronizedXxx()
     * - ConcurrentHashMap
     * - CopyOnWriteArrayList
     * - BlockingQueue
     */
    private void demonstrateThreadSafeCollections() {
        System.out.println("--- THREAD-SAFE COLLECTIONS ---");
        
        // Synchronized collections
        List<String> syncList = Collections.synchronizedList(new ArrayList<>());
        
        // ConcurrentHashMap - High performance concurrent map
        ConcurrentHashMap<String, Integer> concurrentMap = new ConcurrentHashMap<>();
        
        // Multiple threads adding to concurrent map
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        for (int i = 0; i < 3; i++) {
            final int threadId = i;
            executor.submit(() -> {
                for (int j = 0; j < 5; j++) {
                    concurrentMap.put("Thread" + threadId + "-Item" + j, j);
                    syncList.add("Thread" + threadId + "-Item" + j);
                }
            });
        }
        
        shutdownExecutor(executor, "Collection Demo Executor");
        
        System.out.println("ConcurrentHashMap size: " + concurrentMap.size());
        System.out.println("Synchronized list size: " + syncList.size());
        
        // CopyOnWriteArrayList - Good for read-heavy scenarios
        CopyOnWriteArrayList<String> copyOnWriteList = new CopyOnWriteArrayList<>();
        copyOnWriteList.add("Item1");
        copyOnWriteList.add("Item2");
        System.out.println("CopyOnWriteArrayList: " + copyOnWriteList);
        
        // BlockingQueue demonstration
        BlockingQueue<String> blockingQueue = new LinkedBlockingQueue<>(5);
        
        // Producer thread
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    blockingQueue.put("Item" + i);
                    System.out.println("Produced: Item" + i);
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        
        // Consumer thread
        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    String item = blockingQueue.take();
                    System.out.println("Consumed: " + item);
                    Thread.sleep(150);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        
        producer.start();
        consumer.start();
        
        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println();
    }
    
    /**
     * ATOMIC VARIABLES DEMONSTRATION
     * - Lock-free thread-safe operations
     * - AtomicInteger, AtomicLong, AtomicReference
     * - Compare-and-swap operations
     */
    private void demonstrateAtomicVariables() {
        System.out.println("--- ATOMIC VARIABLES ---");
        
        AtomicInteger atomicInt = new AtomicInteger(0);
        
        // Multiple threads incrementing atomic integer
        ExecutorService executor = Executors.newFixedThreadPool(5);
        
        for (int i = 0; i < 5; i++) {
            executor.submit(() -> {
                for (int j = 0; j < 1000; j++) {
                    atomicInt.incrementAndGet(); // Thread-safe increment
                }
            });
        }
        
        shutdownExecutor(executor, "Atomic Demo Executor");
        
        System.out.println("Atomic counter final value: " + atomicInt.get());
        
        // Compare-and-swap operation
        AtomicInteger casExample = new AtomicInteger(10);
        boolean success = casExample.compareAndSet(10, 20);
        System.out.println("CAS operation success: " + success + ", new value: " + casExample.get());
        
        // AtomicReference for objects
        AtomicReference<String> atomicRef = new AtomicReference<>("Initial");
        atomicRef.set("Updated");
        System.out.println("Atomic reference: " + atomicRef.get());
        System.out.println();
    }
    
    /**
     * PRODUCER-CONSUMER PATTERN DEMONSTRATION
     * - Classic synchronization problem
     * - Using wait() and notify()
     * - Using BlockingQueue
     */
    private void demonstrateProducerConsumer() {
        System.out.println("--- PRODUCER-CONSUMER PATTERN ---");
        
        // Using traditional wait/notify
        Buffer buffer = new Buffer(5);
        
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    buffer.produce(i);
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        
        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    buffer.consume();
                    Thread.sleep(150);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        
        producer.start();
        consumer.start();
        
        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println();
    }
    
    // Helper methods and classes
    
    private void demonstrateReadWriteLock() {
        System.out.println("\nReadWriteLock demonstration:");
        ReadWriteLockExample rwLock = new ReadWriteLockExample();
        
        // Multiple readers
        for (int i = 0; i < 3; i++) {
            new Thread(() -> rwLock.read()).start();
        }
        
        // One writer
        new Thread(() -> rwLock.write()).start();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    private void demonstrateFutureAndCallable(ExecutorService executor) {
        System.out.println("\nFuture and Callable:");
        
        // Callable returns a result
        Callable<Integer> task = () -> {
            Thread.sleep(1000);
            return 42;
        };
        
        Future<Integer> future = executor.submit(task);
        
        try {
            System.out.println("Future result: " + future.get(2, TimeUnit.SECONDS));
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            e.printStackTrace();
        }
    }
    
    private void shutdownExecutor(ExecutorService executor, String name) {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
            System.out.println(name + " shutdown completed");
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
    
    // Inner classes for demonstrations
    
    /**
     * Custom Thread class
     */
    static class CustomThread extends Thread {
        private String threadName;
        
        public CustomThread(String name) {
            this.threadName = name;
        }
        
        @Override
        public void run() {
            for (int i = 1; i <= 3; i++) {
                System.out.println(threadName + ": " + i);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
    
    /**
     * Custom Runnable implementation
     */
    static class CustomRunnable implements Runnable {
        private String threadName;
        
        public CustomRunnable(String name) {
            this.threadName = name;
        }
        
        @Override
        public void run() {
            for (int i = 1; i <= 3; i++) {
                System.out.println(threadName + ": " + i);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
    
    /**
     * Synchronized counter class
     */
    static class SynchronizedCounter {
        private int count = 0;
        
        public synchronized void increment() {
            count++;
        }
        
        public synchronized int getCount() {
            return count;
        }
    }
    
    /**
     * Lock-based counter class
     */
    static class LockBasedCounter {
        private int count = 0;
        private final Lock lock = new ReentrantLock();
        
        public void increment() {
            lock.lock();
            try {
                count++;
            } finally {
                lock.unlock();
            }
        }
        
        public int getCount() {
            lock.lock();
            try {
                return count;
            } finally {
                lock.unlock();
            }
        }
    }
    
    /**
     * ReadWriteLock example
     */
    static class ReadWriteLockExample {
        private final ReadWriteLock rwLock = new ReentrantReadWriteLock();
        private final Lock readLock = rwLock.readLock();
        private final Lock writeLock = rwLock.writeLock();
        private String data = "Initial Data";
        
        public void read() {
            readLock.lock();
            try {
                System.out.println("Reading: " + data + " by " + Thread.currentThread().getName());
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                readLock.unlock();
            }
        }
        
        public void write() {
            writeLock.lock();
            try {
                System.out.println("Writing data by " + Thread.currentThread().getName());
                data = "Updated Data";
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                writeLock.unlock();
            }
        }
    }
    
    /**
     * Producer-Consumer buffer using wait/notify
     */
    static class Buffer {
        private final int[] buffer;
        private int count = 0;
        private int in = 0;
        private int out = 0;
        
        public Buffer(int size) {
            buffer = new int[size];
        }
        
        public synchronized void produce(int item) throws InterruptedException {
            while (count == buffer.length) {
                wait(); // Buffer is full, wait for consumer
            }
            
            buffer[in] = item;
            in = (in + 1) % buffer.length;
            count++;
            System.out.println("Produced: " + item + ", Buffer count: " + count);
            notifyAll(); // Notify waiting consumers
        }
        
        public synchronized int consume() throws InterruptedException {
            while (count == 0) {
                wait(); // Buffer is empty, wait for producer
            }
            
            int item = buffer[out];
            out = (out + 1) % buffer.length;
            count--;
            System.out.println("Consumed: " + item + ", Buffer count: " + count);
            notifyAll(); // Notify waiting producers
            return item;
        }
    }
}