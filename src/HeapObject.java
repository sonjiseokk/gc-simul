import java.util.ArrayList;
import java.util.List;

public class HeapObject { // 힙에 저장되는 객체를 나타내며, GC의 mark 대상이 됩니다.
    int id;
    int age;
    boolean marked = false;
    List<Integer> references;

    public HeapObject(int id) {
        this.id = id;
        this.age = 0;
        this.marked = false;
        this.references = new ArrayList<>();
    }

    void addReference(int objectId) {
        references.add(objectId);
    }

    void removeReference(int objectId) {
        references.remove(objectId);
    }

    void resetMark() {
        marked = false;
    }

    @Override
    public String toString() {
        return "HeapObject{" +
                "id=" + id +
                ", age=" + age +
                ", marked=" + marked +
                ", references=" + references +
                '}';
    }
}
