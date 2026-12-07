class Solution {
    public int uniquePaths(int m, int n) {
        int k = Math.min(m, n) - 1;
        long ways = 1;
        for (int i = 1; i <= k; i++) ways = ways * (m + n - 2 - k + i) / i;
        return (int) ways;
    }
}
