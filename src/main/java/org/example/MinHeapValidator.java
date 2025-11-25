package org.example;

public class MinHeapValidator {

    public static boolean isMinHeap(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;

            if (left < n && arr[i] > arr[left]) return false;
            if (right < n && arr[i] > arr[right]) return false;
        }
        System.out.println("Aplicação na vida real: Verificar se uma estrutura enviada por outra máquina realmente satisfaz a propriedade de Min-Heap antes de processá-la.");
        return true;
    }
}


