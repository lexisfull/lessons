package com.multithreading.practice;

/**
 * Потокобезопасный счетчик с использованием synchronized.
 */
public class SynchronizedCounter {

    private long count;

    public synchronized void increment() {
        count++;
    }

    public synchronized long getCount() {
        return this.count;
    }
}
