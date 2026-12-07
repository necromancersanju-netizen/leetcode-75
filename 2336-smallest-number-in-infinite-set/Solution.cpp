#include <bits/stdc++.h>
using namespace std;

class SmallestInfiniteSet {
    int next = 1;
    set<int> restored;
public:
    int popSmallest() {
        if (restored.empty()) return next++;
        int value = *restored.begin();
        restored.erase(restored.begin());
        return value;
    }
    void addBack(int num) {
        if (num < next) restored.insert(num);
    }
};
