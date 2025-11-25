package org.example;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== Exercício 1 ===");
        int[] arr = {5,1,9,3,14,7,2};
        System.out.println(lista_prioridade.FindKthLargest.findKthLargest(arr, 3));

        System.out.println("\n=== Exercício 2 ===");
        List<List<Integer>> listas = new ArrayList<>();
        listas.add(Arrays.asList(1,4,7));
        listas.add(Arrays.asList(2,5,6));
        listas.add(Arrays.asList(0,3,8,9));
        System.out.println(MergeKSortedLists.mergeKSortedLists(listas));

        System.out.println("\n=== Exercício 3 ===");
        DualPriorityQueue dpq = new DualPriorityQueue();
        dpq.insert(5);
        dpq.insert(1);
        dpq.insert(9);
        System.out.println("Min: " + dpq.getMin());
        System.out.println("Max: " + dpq.getMax());

        System.out.println("\n=== Exercício 4 ===");
        int[] heap = {1,3,2,7,6,4};
        System.out.println("É Min-Heap? " + MinHeapValidator.isMinHeap(heap));

        System.out.println("\n=== Exercício 5 ===");
        MedianFinder mf = new MedianFinder();
        int[] fluxo = {5,2,3,4};
        for (int v : fluxo) {
            mf.addNum(v);
            System.out.println("Mediana após inserir " + v + ": " + mf.findMedian());
        }
    }
}
