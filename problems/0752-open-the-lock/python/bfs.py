class Solution:
    def openLock(self, deadends: List[str], target: str) -> int:
        blocked = set(deadends)  # deadends, and later every visited state
        if "0000" in blocked:
            return -1
        blocked.add("0000")
        queue = deque([("0000", 0)])
        while queue:
            cur, turns = queue.popleft()
            if cur == target:
                return turns
            for w in range(4):
                digit = int(cur[w])
                for step in (-1, 1):
                    nxt = cur[:w] + str((digit + step) % 10) + cur[w + 1:]  # 9 -> 0 and 0 -> 9 wrap
                    if nxt not in blocked:
                        blocked.add(nxt)
                        queue.append((nxt, turns + 1))
        return -1
