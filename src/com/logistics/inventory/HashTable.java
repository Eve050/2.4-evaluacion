package com.logistics.inventory;

public class HashTable {

    private Entry[] table;

    public HashTable(int size) {
        table = new Entry[size];
    }

    private int hash(String key) {
        return Math.abs(key.hashCode()) % table.length;
    }

    public void put(String key, String value) {
        int index = hash(key);
        Entry e = table[index];

        while (e != null) {
            if (e.key.equals(key)) {
                e.value = value;
                return;
            }
            e = e.next;
        }

        Entry newEntry = new Entry(key, value);
        newEntry.next = table[index];
        table[index] = newEntry;
    }

    public String get(String key) {
        int index = hash(key);
        Entry e = table[index];

        while (e != null) {
            if (e.key.equals(key))
                return e.value;
            e = e.next;
        }
        return null;
    }
}
