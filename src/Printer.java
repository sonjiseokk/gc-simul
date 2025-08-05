public class Printer { // 현재 힙과 스택의 상태를 시각적으로 출력하는 유틸리티 클래스입니다.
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
