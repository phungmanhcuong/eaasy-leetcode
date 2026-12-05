class Solution:
    def minimumJumps(self, forbidden: List[int], a: int, b: int, x: int) -> int:
        blocked = set(forbidden)
        limit = max([x] + forbidden) + a + b  # going further never helps
        seen = {(0, False)}  # (position, arrived by jumping back?)
        queue = deque([(0, False, 0)])
        while queue:
            pos, went_back, steps = queue.popleft()
            if pos == x:
                return steps
            fwd = pos + a
            if fwd <= limit and fwd not in blocked and (fwd, False) not in seen:
                seen.add((fwd, False))
                queue.append((fwd, False, steps + 1))
            back = pos - b
            if not went_back and back >= 0 and back not in blocked and (back, True) not in seen:
                seen.add((back, True))  # no two backward jumps in a row
                queue.append((back, True, steps + 1))
        return -1
