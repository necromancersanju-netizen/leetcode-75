#include <bits/stdc++.h>
using namespace std;

class Solution {
    struct Hash {
        size_t operator()(const vector<int>& row) const {
            size_t hash = 0;
            for (int x : row) hash = hash * 1000003 + x;
            return hash;
        }
    };
public:
    int equalPairs(vector<vector<int>>& grid) {
        unordered_map<vector<int>, int, Hash> counts;
        for (auto& row : grid) ++counts[row];
        int total = 0;
        vector<int> column(grid.size());
        for (int c = 0; c < grid.size(); ++c) {
            for (int r = 0; r < grid.size(); ++r) column[r] = grid[r][c];
            auto it = counts.find(column);
            if (it != counts.end()) total += it->second;
        }
        return total;
    }
};
