from __future__ import annotations
from heapq import heappop, heappush

class SmallestInfiniteSet:
    def __init__(self):
        self.next_num = 1
        self.heap = []
        self.restored = set()

    def popSmallest(self) -> int:
        if self.heap:
            value = heappop(self.heap)
            self.restored.remove(value)
            return value
        self.next_num += 1
        return self.next_num - 1

    def addBack(self, num: int) -> None:
        if num < self.next_num and num not in self.restored:
            self.restored.add(num)
            heappush(self.heap, num)
