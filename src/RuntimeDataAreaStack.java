import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class RuntimeDataAreaStack { // 객체 참조가 저장되는 스택을 나타내며, GC의 루트가 됩니다.
    private final Deque<Integer> stack = new ArrayDeque<>();

    public void push(int objectId) {
        stack.offer(objectId);
    }

    public Integer pop() {
        return stack.poll();
    }

    public List<Integer> snapshot() {
        return new ArrayList<>(stack);
    }
}
