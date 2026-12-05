class Solution:
    def isEscapePossible(self, blocked: List[List[int]], source: List[int], target: List[int]) -> bool:
        size = 1_000_000
        walls = {(r, c) for r, c in blocked}
        # B blockers (with the grid edges) can enclose at most B * (B - 1) / 2 cells
        limit = len(blocked) * (len(blocked) - 1) // 2

        def not_trapped(start: Tuple[int, int], goal: Tuple[int, int]) -> bool:
            """True if the search reaches the goal or visits more cells than any enclosure can hold."""
            seen = {start}
            queue = deque([start])
            while queue:
                if len(seen) > limit:
                    return True  # too many cells for a closed region: this side is in the open
                r, c = queue.popleft()
                if (r, c) == goal:
                    return True
                for cell in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                    if 0 <= cell[0] < size and 0 <= cell[1] < size and cell not in walls and cell not in seen:
                        seen.add(cell)
                        queue.append(cell)
            return False  # the reachable region is exhausted without finding the other point

        s, t = tuple(source), tuple(target)
        return not_trapped(s, t) and not_trapped(t, s)
