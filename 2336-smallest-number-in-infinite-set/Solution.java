import java.util.*;

class SmallestInfiniteSet {
    private int next = 1;
    private final TreeSet<Integer> restored = new TreeSet<>();

    public int popSmallest() {
        return restored.isEmpty() ? next++ : restored.pollFirst();
    }

    public void addBack(int num) {
        if (num < next) restored.add(num);
    }
}
