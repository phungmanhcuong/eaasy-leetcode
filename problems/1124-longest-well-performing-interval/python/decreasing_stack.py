class Solution:
    def longestWPI(self, hours: List[int]) -> int:
        prefix = [0]
        for h in hours:
            prefix.append(prefix[-1] + (1 if h > 8 else -1))
        stack = []  # indices with strictly decreasing prefix values
        for i, p in enumerate(prefix):
            if not stack or p < prefix[stack[-1]]:
                stack.append(i)  # only a new minimum can be a better left end
        best = 0
        for j in range(len(prefix) - 1, -1, -1):
            while stack and prefix[stack[-1]] < prefix[j]:
                best = max(best, j - stack.pop())  # j is the farthest right end for this left end
        return best
