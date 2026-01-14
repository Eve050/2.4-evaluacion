package com.logistics.sorting;

import com.logistics.container.PackageItem;

public class PrioritySorter {

    public static void insertionSort(PackageItem[] arr) {

        for (int i = 1; i < arr.length; i++) {
            PackageItem key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j].getPriority() > key.getPriority()) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
}
