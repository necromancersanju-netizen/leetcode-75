#include <bits/stdc++.h>
using namespace std;

class Solution {
public:
    string decodeString(string s) {
        string out;
        vector<pair<size_t, int>> frames;
        int count = 0;
        for (char ch : s) {
            if (isdigit(ch)) count = count * 10 + ch - '0';
            else if (ch == '[') {
                frames.emplace_back(out.size(), count);
                count = 0;
            } else if (ch == ']') {
                auto [start, repeat] = frames.back();
                frames.pop_back();
                size_t length = out.size() - start;
                while (--repeat) out.append(out, start, length);
            } else out.push_back(ch);
        }
        return out;
    }
};
