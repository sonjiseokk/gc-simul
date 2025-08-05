import java.util.ArrayList;
import java.util.List;

public class HeapObject {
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
