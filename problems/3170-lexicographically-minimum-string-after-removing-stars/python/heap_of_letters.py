class Solution:
    def clearStars(self, s: str) -> str:
        gone = [False] * len(s)
        heap = []  # (letter, -position): smallest letter first, then the rightmost copy
        for i, c in enumerate(s):
            if c == "*":
                gone[i] = True
                _, neg = heapq.heappop(heap)
                gone[-neg] = True  # delete the smallest letter to the left
            else:
                heapq.heappush(heap, (c, -i))
        return "".join(c for i, c in enumerate(s) if not gone[i])
