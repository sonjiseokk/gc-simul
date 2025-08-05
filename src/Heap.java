import java.util.Arrays;

public class Heap { // 객체들이 실제로 저장되는 메모리 공간인 힙을 나타냅니다.
    HeapObject[] eden;
    HeapObject[] survivor1;
    HeapObject[] survivor2;
    HeapObject[] old;

    int edenIdx;
    int survivor1Idx;
    int survivor2Idx;
    int oldIdx;

    boolean survivorFlag; // true -> 1, false -> 2


    public Heap() {
        this.eden = new HeapObject[Constant.HEAP_SIZE];
        this.survivor1 = new HeapObject[Constant.HEAP_SIZE];
        this.survivor2 = new HeapObject[Constant.HEAP_SIZE];
        this.old = new HeapObject[Constant.HEAP_SIZE];
        this.edenIdx = 0;
        this.survivor1Idx = 0;
        this.survivor2Idx = 0;
        this.oldIdx = 0;
        this.survivorFlag = true;
    }

    int allocateInEden(HeapObject obj) {
        // 에덴 영역 초과
        if (edenIdx >= eden.length) {
            throw new RuntimeException("Eden is full, trigger Minor GC");
        }

        // 할당 후, 인덱스 추가
        eden[edenIdx] = obj;
        return edenIdx++;
    }

    boolean promoteToOld(HeapObject obj) {
        // 에덴 영역 초과
        if (oldIdx >= old.length) {
            return false;
        }

        // 할당 후, 인덱스 추가
        old[oldIdx++] = obj;
        return true;
    }

    // id로 객체 찾기 (Eden + Survivors + Old 모두 탐색)
    public HeapObject findObject(int id) {
        for (HeapObject o : eden) if (o != null && o.id == id) return o;
        for (HeapObject o : survivor1) if (o != null && o.id == id) return o;
        for (HeapObject o : survivor2) if (o != null && o.id == id) return o;
        for (HeapObject o : old) if (o != null && o.id == id) return o;
        return null;
    }

    public boolean isInEden(HeapObject obj) {
        for (HeapObject o : eden) if (o != null && o.id == obj.id) return true;
        return false;
    }

    public void clearEden() {
        eden = new HeapObject[Constant.HEAP_SIZE];
        edenIdx = 0;
    }

    public void clearSurvivor(HeapObject[] survivor) {
        Arrays.fill(survivor, null);
        if (survivor == survivor1) survivor1Idx = 0;
        else survivor2Idx = 0;
    }

    public void resetMarks() {
        for (HeapObject o : eden) if (o != null) o.resetMark();
        for (HeapObject o : survivor1) if (o != null) o.resetMark();
        for (HeapObject o : survivor2) if (o != null) o.resetMark();
        for (HeapObject o : old) if (o != null) o.resetMark();
    }
}