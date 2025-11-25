package org.example;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class DualPriorityQueue {

    private PriorityQueue<Integer> minHeap;
    private PriorityQueue<Integer> maxHeap;
    private Map<Integer, Integer> countMap;

    public DualPriorityQueue() {
        minHeap = new PriorityQueue<>();
        maxHeap = new PriorityQueue<>((a,b) -> b - a);
        countMap = new HashMap<>();
    }

    public void insert(int value) {
        minHeap.offer(value);
        maxHeap.offer(value);
        countMap.put(value, countMap.getOrDefault(value, 0) + 1);
    }

    private void pruneHeap(PriorityQueue<Integer> heap) {
        while (!heap.isEmpty()) {
            int top = heap.peek();
            if (countMap.getOrDefault(top, 0) == 0) {
                heap.poll();
            } else {
                break;
            }
        }
    }

    public Integer getMax() {
        pruneHeap(maxHeap);
        return maxHeap.isEmpty() ? null : maxHeap.peek();
    }

    public Integer getMin() {
        pruneHeap(minHeap);
        return minHeap.isEmpty() ? null : minHeap.peek();
    }

    public Integer removeMax() {
        pruneHeap(maxHeap);
        if (maxHeap.isEmpty()) return null;
        int value = maxHeap.poll();
        countMap.put(value, countMap.get(value) - 1);
        return value;
    }

    public Integer removeMin() {
        pruneHeap(minHeap);
        if (minHeap.isEmpty()) return null;
        int value = minHeap.poll();
        countMap.put(value, countMap.get(value) - 1);
        System.out.println("Aplicação na vida real: Sistemas de leilão que precisam acessar maior lance e menor lance válido rapidamente.");
        return value;
    }
}
