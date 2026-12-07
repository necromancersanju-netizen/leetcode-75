class Solution:
    def longestCommonSubsequence(self, a: str, b: str) -> int:
        if len(b) > len(a):
            a, b = b, a
        dp = [0] * (len(b) + 1)
        for i, x in enumerate(a, 1):
            diagonal = dp[0]
            dp[0] = 0
            for j, y in enumerate(b, 1):
                above = dp[j]
                if x == y:
                    dp[j] = diagonal + 1
                else:
                    dp[j] = max(above, dp[j - 1])
                diagonal = above
        return dp[-1]
