package com.database;

import com.database.exceptions.KeyNotFoundException;

import java.util.HashMap;
import java.util.Map;

public class Database<T> {
    private Map<Integer, Entry<T>> store;
    private boolean running;

    public Database() {
        this.store = new HashMap<>();
        this.running = true;
    }

    public synchronized void put(Integer key, T value, Long ttl) {
        long expiryTime = -1;
        if (ttl != null) {
            expiryTime = System.currentTimeMillis() + ttl;
        }
        Entry<T> entry = new Entry<>(value, expiryTime);
        store.put(key, entry);
        System.out.println("✅ PUT: Key " + key + " stored");
    }

    public synchronized T get(Integer key) throws KeyNotFoundException {
        Entry<T> entry = store.get(key);

        if (entry == null) {
            throw new KeyNotFoundException("Key not found: " + key);
        }

        if (entry.isExpired()) {
            store.remove(key);
            throw new KeyNotFoundException("Key expired: " + key);
        }

        return entry.getValue();
    }

    public synchronized void delete(Integer key) throws KeyNotFoundException {
        if (!store.containsKey(key)) {
            throw new KeyNotFoundException("Key not found: " + key);
        }
        store.remove(key);
        System.out.println("🗑️  DELETE: Key " + key + " removed");
    }

    public synchronized void stop() {
        running = false;
        System.out.println("⏸️  Database STOPPED");
    }

    public synchronized void start() {
        running = true;
        System.out.println("▶️  Database STARTED");
    }

    public boolean isRunning() {
        return running;
    }
}