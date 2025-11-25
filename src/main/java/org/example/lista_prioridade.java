package org.example;

import java.util.*;

public class lista_prioridade {


    public class FindKthLargest {

        public static List<Integer> findKthLargest(int[] arr, int k) {
            if (k <= 0) return Collections.emptyList();

            PriorityQueue<Integer> minHeap = new PriorityQueue<>();

            for (int value : arr) {
                minHeap.offer(value);
                if (minHeap.size() > k) {
                    minHeap.poll();
                }
            }

            List<Integer> result = new ArrayList<>(minHeap);
            result.sort(Comparator.reverseOrder());
            System.out.println("Aplicação na vida real: Encontrar os K produtos mais vendidos, ou os K clientes que mais gastaram.");
            return result;
        }
    }
}