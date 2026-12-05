class Solution:
    def shortestToChar(self, s: str, c: str) -> List[int]:
        n = len(s)
        res = [-1] * n
        queue = deque()
        for i, ch in enumerate(s):
            if ch == c:
                res[i] = 0  # every occurrence is a source
                queue.append(i)
        while queue:
            i = queue.popleft()
            for j in (i - 1, i + 1):
                if 0 <= j < n and res[j] < 0:
                    res[j] = res[i] + 1
                    queue.append(j)
        return res
