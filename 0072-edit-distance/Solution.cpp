#include <bits/stdc++.h>
using namespace std;

class Solution {
public:
    int minDistance(string& a, string& b) {
        if (b.size() > a.size()) return minDistance(b, a);
        vector<int> dp(b.size() + 1);
        for (int j = 1; j < dp.size(); j++) dp[j] = j;
        for (int i = 1; i <= a.size(); i++) {
            int diagonal = dp[0];
            dp[0] = i;
            for (int j = 1; j <= b.size(); j++) {
                int above = dp[j];
                if (a[i - 1] == b[j - 1]) dp[j] = diagonal;
                else dp[j] = 1 + min(diagonal, min(above, dp[j - 1]));
                diagonal = above;
            }
        }
        return dp[b.size()];
    }
};
