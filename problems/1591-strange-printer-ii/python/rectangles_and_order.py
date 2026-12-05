class Solution:
    def isPrintable(self, targetGrid: List[List[int]]) -> bool:
        box = {}  # colour -> [top, bottom, left, right] of the rectangle it must have covered
        for r, row in enumerate(targetGrid):
            for c, col in enumerate(row):
                t, b, l, rt = box.get(col, (r, r, c, c))
                box[col] = (min(t, r), max(b, r), min(l, c), max(rt, c))
        after = {col: set() for col in box}  # after[a]: colours printed after a
        for a, (t, b, l, rt) in box.items():
            for r in range(t, b + 1):
                for c in range(l, rt + 1):
                    if targetGrid[r][c] != a:
                        after[a].add(targetGrid[r][c])  # it covers part of a's rectangle, so it came later
        in_degree = Counter(x for s in after.values() for x in s)
        ready = deque(col for col in box if in_degree[col] == 0)  # topological sort
        done = 0
        while ready:
            a = ready.popleft()
            done += 1
            for b in after[a]:
                in_degree[b] -= 1
                if in_degree[b] == 0:
                    ready.append(b)
        return done == len(box)  # every colour could be placed in some order: no cycle
