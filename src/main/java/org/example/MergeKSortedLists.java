package org.example;

import java.util.*;

public class MergeKSortedLists {

    private static class Node implements Comparable<Node> {
        int value;
        int listIndex;
        int elementIndex;

        Node(int value, int listIndex, int elementIndex) {
            this.value = value;
            this.listIndex = listIndex;
            this.elementIndex = elementIndex;
        }

        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.value, other.value);
        }
    }

    public static List<Integer> mergeKSortedLists(List<List<Integer>> lists) {
        PriorityQueue<Node> minHeap = new PriorityQueue<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < lists.size(); i++) {
            if (!lists.get(i).isEmpty()) {
                minHeap.offer(new Node(lists.get(i).get(0), i, 0));
            }
        }

        while (!minHeap.isEmpty()) {
            Node node = minHeap.poll();
            result.add(node.value);

            int nextIndex = node.elementIndex + 1;

            if (nextIndex < lists.get(node.listIndex).size()) {
                minHeap.offer(new Node(lists.get(node.listIndex).get(nextIndex), node.listIndex, nextIndex));
            }
        }
        System.out.println("Aplicação na vida real: Unificar logs de servidores diferentes, todos já ordenados por tempo.");
        return result;
    }
}
