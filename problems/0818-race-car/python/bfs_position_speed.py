class Solution:
    def racecar(self, target: int) -> int:
        seen = {(0, 1)}
        queue = deque([(0, 1, 0)])  # (position, speed, steps)
        while queue:
            pos, speed, steps = queue.popleft()
            if pos == target:
                return steps
            # A: move, then double the speed; positions far outside (0, 2 * target) are never useful
            nxt = (pos + speed, speed * 2)
            if 0 < nxt[0] < 2 * target and nxt not in seen:
                seen.add(nxt)
                queue.append((nxt[0], nxt[1], steps + 1))
            # R: stay, speed becomes -1 or +1
            nxt = (pos, -1 if speed > 0 else 1)
            if nxt not in seen:
                seen.add(nxt)
                queue.append((nxt[0], nxt[1], steps + 1))
        return -1
