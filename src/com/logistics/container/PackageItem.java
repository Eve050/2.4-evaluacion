package com.logistics.container;

public class PackageItem {

    private String id;
    private int priority;

    public PackageItem(String id, int priority) {
        this.id = id;
        this.priority = priority;
    }

    public int getPriority() {
        return priority;
    }

    public String toString() {
        return id + " | Prioridad: " + priority;
    }
}
