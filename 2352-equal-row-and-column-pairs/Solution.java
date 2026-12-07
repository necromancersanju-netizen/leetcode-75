import java.util.*;

class Solution {
    public int equalPairs(int[][] grid) {
        Map<List<Integer>, Integer> counts = new HashMap<>();
        for (int[] row : grid) {
            List<Integer> key = new ArrayList<>();
            for (int value : row) key.add(value);
            counts.merge(key, 1, Integer::sum);
        }
        int total = 0;
        for (int col = 0; col < grid.length; col++) {
            List<Integer> key = new ArrayList<>();
            for (int[] row : grid) key.add(row[col]);
            total += counts.getOrDefault(key, 0);
        }
        return total;
    }
}
