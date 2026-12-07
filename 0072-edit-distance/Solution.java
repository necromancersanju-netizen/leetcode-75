class Solution {
    public int minDistance(String a, String b) {
        if (b.length() > a.length()) return minDistance(b, a);
        int[] dp = new int[b.length() + 1];
        for (int j = 1; j < dp.length; j++) dp[j] = j;
        for (int i = 1; i <= a.length(); i++) {
            int diagonal = dp[0];
            dp[0] = i;
            for (int j = 1; j <= b.length(); j++) {
                int above = dp[j];
                if (a.charAt(i - 1) == b.charAt(j - 1)) dp[j] = diagonal;
                else dp[j] = 1 + Math.min(diagonal, Math.min(above, dp[j - 1]));
                diagonal = above;
            }
        }
        return dp[b.length()];
    }
}
