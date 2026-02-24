package org.example;

import java.util.LinkedList;

public class HashEncadeamento {
    static class Entry {
        String key;
        int value;
        Entry(String k, int v) {
            key = k;
            value = v;
        }
    }
    LinkedList<Entry>[] table = new LinkedList[5];
    public HashEncadeamento() {
        for (int i = 0; i < table.length; i++) {
            table[i] = new LinkedList<>();
        }
    }
    int hash(String key) {
        return Math.abs(key.hashCode()) % table.length;
    }
    void put(String key, int value) {
        int idx = hash(key);
        table[idx].add(new Entry(key, value));
    }
    void print() {
        for (int i = 0; i < table.length; i++) {
            System.out.print(i + ": ");
            for (Entry e : table[i]) {
                System.out.print("(" + e.key + "," + e.value + ") ");
            }
            System.out.println();

        }
    }
    public static void main(String[] args) {
        HashEncadeamento h = new HashEncadeamento();
        h.put("ana", 10);
        h.put("joao", 20);
        h.put("bia", 30);
        h.print();
    }
}