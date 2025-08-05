import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class RuntimeDataAreaStack {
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
