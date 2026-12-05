class Solution:
    def kSimilarity(self, s1: str, s2: str) -> int:
        if s1 == s2:
            return 0
        seen = {s1}
        queue = deque([(s1, 0)])
        while queue:
            cur, swaps = queue.popleft()
            i = 0
            while cur[i] == s2[i]:
                i += 1  # the first position that is still wrong
            for j in range(i + 1, len(cur)):
                # bring the needed letter to position i; never disturb a position that is already right
                if cur[j] == s2[i] and cur[j] != s2[j]:
                    nxt = cur[:i] + cur[j] + cur[i + 1:j] + cur[i] + cur[j + 1:]
                    if nxt == s2:
                        return swaps + 1
                    if nxt not in seen:
                        seen.add(nxt)
                        queue.append((nxt, swaps + 1))
        return -1
