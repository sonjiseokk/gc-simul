public class Printer {
    public static void printHeap(Heap heap) {
        System.out.println("----------------------------");
        System.out.println("[Eden]");
        printArray(heap.eden);
        System.out.println("[Survivor1]");
        printArray(heap.survivor1);
        System.out.println("[Survivor2]");
        printArray(heap.survivor2);
        System.out.println("[Old]");
        printArray(heap.old);
        System.out.println();
        System.out.println("----------------------------");
    }

    private static void printArray(HeapObject[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) System.out.println("  index " + i + ": " + arr[i]);
        }
    }
}
