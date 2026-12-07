from __future__ import annotations
from itertools import count

class Solution:
    def decodeString(self, s: str) -> str:
        out = []
        frames = []
        count = 0
        for ch in s:
            if ch.isdigit():
                count = count * 10 + int(ch)
            elif ch == '[':
                frames.append((len(out), count))
                count = 0
            elif ch == ']':
                start, repeat = frames.pop()
                if repeat > 1:
                    out.extend(out[start:] * (repeat - 1))
            else:
                out.append(ch)
        return ''.join(out)
