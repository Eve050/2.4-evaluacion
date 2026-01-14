package com.logistics.main;

import com.logistics.container.PackageItem;
import com.logistics.inventory.HashTable;
import com.logistics.routes.RouteManager;
import com.logistics.sorting.PrioritySorter;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== SISTEMA LOGISTICO ===");

        HashTable inventory = new HashTable(10);
        inventory.put("PKG1", "En transito");
        inventory.put("PKG2", "Entregado");

        System.out.println("PKG1 -> " + inventory.get("PKG1"));
        System.out.println("PKG2 -> " + inventory.get("PKG2"));

        RouteManager routes = new RouteManager();
        routes.add("Quito");
        routes.add("Guayaquil");
        routes.add("Cuenca");

        System.out.println("\nRutas:");
        routes.printRoutes();

        PackageItem[] packages = {
                new PackageItem("P1", 3),
                new PackageItem("P2", 1),
                new PackageItem("P3", 2)
        };

        PrioritySorter.insertionSort(packages);

        System.out.println("\nOrden por prioridad:");
        for (PackageItem p : packages) {
            System.out.println(p);
        }
    }
}
