class Solution:
    def findLexSmallestString(self, s: str, a: int, b: int) -> str:
        seen = {s}
        queue = deque([s])
        best = s
        while queue:
            cur = queue.popleft()
            best = min(best, cur)
            added = "".join(str((int(c) + a) % 10) if i % 2 else c for i, c in enumerate(cur))  # operation 1
            rotated = cur[-b:] + cur[:-b]  # operation 2
            for nxt in (added, rotated):
                if nxt not in seen:
                    seen.add(nxt)
                    queue.append(nxt)
        return best
