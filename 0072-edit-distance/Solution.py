class Solution:
    def minDistance(self, a: str, b: str) -> int:
        if len(b) > len(a):
            a, b = b, a
        dp = list(range(len(b) + 1))
        for i, x in enumerate(a, 1):
            diagonal = dp[0]
            dp[0] = i
            for j, y in enumerate(b, 1):
                above = dp[j]
                if x == y:
                    dp[j] = diagonal
                else:
                    dp[j] = 1 + min(diagonal, above, dp[j - 1])
                diagonal = above
        return dp[-1]
