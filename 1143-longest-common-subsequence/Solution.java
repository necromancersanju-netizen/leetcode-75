class Solution {
    public int longestCommonSubsequence(String a, String b) {
        if (b.length() > a.length()) return longestCommonSubsequence(b, a);
        int[] dp = new int[b.length() + 1];
        
        for (int i = 1; i <= a.length(); i++) {
            int diagonal = dp[0];
            dp[0] = 0;
            for (int j = 1; j <= b.length(); j++) {
                int above = dp[j];
                if (a.charAt(i - 1) == b.charAt(j - 1)) dp[j] = diagonal + 1;
                else dp[j] = Math.max(above, dp[j - 1]);
                diagonal = above;
            }
        }
        return dp[b.length()];
    }
}
