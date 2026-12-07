from __future__ import annotations
from collections import Counter

class Solution:
    def equalPairs(self, grid: list[list[int]]) -> int:
        rows = Counter(map(tuple, grid))
        return sum(rows[column] for column in zip(*grid))
