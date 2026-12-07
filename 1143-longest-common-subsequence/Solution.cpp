#include <bits/stdc++.h>
using namespace std;

class Solution {
public:
    int longestCommonSubsequence(string& a, string& b) {
        if (b.size() > a.size()) return longestCommonSubsequence(b, a);
        vector<int> dp(b.size() + 1);
        
        for (int i = 1; i <= a.size(); i++) {
            int diagonal = dp[0];
            dp[0] = 0;
            for (int j = 1; j <= b.size(); j++) {
                int above = dp[j];
                if (a[i - 1] == b[j - 1]) dp[j] = diagonal + 1;
                else dp[j] = max(above, dp[j - 1]);
                diagonal = above;
            }
        }
        return dp[b.size()];
    }
};
