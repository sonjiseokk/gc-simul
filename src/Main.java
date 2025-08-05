
public class Main {
    public static void main(String[] args) throws InterruptedException { // 가비지 컬렉션 시뮬레이션의 메인 루프입니다.
        // 힙, 가비지 컬렉터 생성
        Heap heap = new Heap();
        RuntimeDataAreaStack dataAreaStack = new RuntimeDataAreaStack();
        GC gc = new GC(heap, dataAreaStack);

        // 객체 3개 생성 → Eden
        heap.allocateInEden(new HeapObject(1));
        heap.allocateInEden(new HeapObject(2));
        heap.allocateInEden(new HeapObject(3));

        // 데이터 스택에도 힙 객체의 포인터 변수가 저장
        dataAreaStack.push(1);
        dataAreaStack.push(2);
        dataAreaStack.push(3);

        // 꽉찬 상태 출력
        Printer.printHeap(heap);

        // 하나 더 추가 해서, minor gc 실행
        try {
            heap.allocateInEden(new HeapObject(4));
            dataAreaStack.push(4);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());

            gc.minorGC();

            heap.allocateInEden(new HeapObject(4));
            dataAreaStack.push(4);
        }
        
        // 에덴 초기화, 서바이버 이동
        Printer.printHeap(heap);

        // 서바이버까지도 채우는 작업 수행
        for (int i = 5; i <= 8; i++) {
            try {
                heap.allocateInEden(new HeapObject(i));
                dataAreaStack.push(i);
                Printer.printHeap(heap);
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());

                gc.minorGC();

                heap.allocateInEden(new HeapObject(i));
                dataAreaStack.push(i);
            }
        }

        // Old 세대 확인
        Printer.printHeap(heap);
    }
}