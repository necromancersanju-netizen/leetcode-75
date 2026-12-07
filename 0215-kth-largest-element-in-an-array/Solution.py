from __future__ import annotations
from itertools import count
from collections import Counter

class Solution:
    def findKthLargest(self, nums: list[int], k: int) -> int:
        cnt = Counter(nums)
        for i in count(max(cnt), -1):
            k -= cnt[i]
            if k <= 0:
                return i
