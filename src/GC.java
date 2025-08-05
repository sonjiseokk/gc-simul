import java.util.LinkedList;
import java.util.Queue;

public class GC {
    Heap heap;
    RuntimeDataAreaStack dataAreaStack;

    public GC(Heap heap, RuntimeDataAreaStack dataAreaStack) {
        this.heap = heap;
        this.dataAreaStack = dataAreaStack;
    }

    public Queue<HeapObject> scan() {
        Queue<HeapObject> queue = new LinkedList<>();

        // 스택 영역을 그대로 뒤져서 루트 참조를 큐에 넣음
        for (Integer rootId : dataAreaStack.snapshot()) {
            HeapObject obj = heap.findObject(rootId);
            if (obj != null) {
                queue.add(obj);
            }
        }

        return queue;
    }

    public void minorGC() { // Mark and Sweep 알고리즘을 통해 메모리를 정리합니다.
        System.out.println(">>> Minor GC Start");
        // true : 1 -> 2
        // false : 2 -> 1
        HeapObject[] from = heap.survivorFlag ? heap.survivor1 : heap.survivor2;
        HeapObject[] to = heap.survivorFlag ? heap.survivor2 : heap.survivor1;
        int toPtr = 0;

        // BFS 탐색 위한 큐 변환 (실제론 Runtime Data Area의 스택 영역에서 포인터 값 수집)
        Queue<HeapObject> queue = scan(); // GC Root에서부터 참조되는 객체들을 가져옵니다.

        while (!queue.isEmpty()) { // 큐가 빌 때까지 너비 우선 탐색(BFS)을 수행하여 살아있는 객체를 식별합니다.
            HeapObject obj = queue.poll();
            if (!obj.marked) {
                obj.marked = true;

                if (heap.isInEden(obj)) {
                    // Eden에 있던 애들은 무조건 To-Survivor로 복사합니다.
                    obj.age = 1;
                    if (toPtr >= to.length) { // Survivor 공간 부족
                        // Promotion Failure 발생
                        boolean promoted = heap.promoteToOld(obj);
                        if (!promoted) {
                            System.out.println("Old Full during Survivor overflow → Trigger Major GC");
                            majorGC();
                            heap.promoteToOld(obj);
                        }
                    } else {
                        to[toPtr++] = obj;
                    }
                } else {
                    // From-Survivor에 있던 애들은 age를 1 증가시킵니다.
                    obj.age++;
                    if (obj.age >= Constant.PROMOTION_AGE) {
                        // 설정된 age 이상이 되면 Old 세대로 승격(promote)시킵니다.
                        boolean promoted = heap.promoteToOld(obj);
                        if (!promoted) {
                            System.out.println("Old Full during promotion → Trigger Major GC");
                            // Old Full → Major GC 실행
                            majorGC();
                            heap.promoteToOld(obj);
                        }
                    } else {
                        to[toPtr++] = obj;
                    }
                }

                // 참조 객체들도 큐에 추가
                for (Integer ref : obj.references) {
                    HeapObject child = heap.findObject(ref);
                    if (child != null) queue.add(child);
                }
            }
        }

        // Eden, From-Survivor 비우기
        heap.clearEden();
        heap.clearSurvivor(from);

        // Survivor swap
        heap.survivorFlag = !heap.survivorFlag;

        heap.resetMarks();
    }

    // Major GC
    public void majorGC() {
        System.out.println(">>> Major GC Start");

        // 1. Mark: GC Root로부터 모든 참조를 따라가며 살아있는 객체를 식별합니다.
        Queue<HeapObject> queue = scan();

        while (!queue.isEmpty()) {
            HeapObject obj = queue.poll();
            if (!obj.marked) {
                obj.marked = true;
                for (Integer ref : obj.references) {
                    HeapObject child = heap.findObject(ref);
                    if (child != null) queue.add(child);
                }
            }
        }

        // 2. Sweep: 힙 전체를 순회하며 mark되지 않은 객체(쓰레기)를 메모리에서 해제합니다.
        for (int i = 0; i < heap.old.length; i++) {
            HeapObject obj = heap.old[i];
            if (obj != null && !obj.marked) {
                heap.old[i] = null; // 해제
            }
        }

        // 3. Compact: 메모리 단편화를 줄이기 위해 살아있는 객체들을 힙의 한쪽으로 모읍니다.
        int nextFree = 0;
        for (int i = 0; i < heap.old.length; i++) {
            if (heap.old[i] != null) {
                heap.old[nextFree++] = heap.old[i];
            }
        }
        for (int i = nextFree; i < heap.old.length; i++) {
            heap.old[i] = null;
        }

        heap.resetMarks();
        System.out.println(">>> Major GC End");
    }
}
