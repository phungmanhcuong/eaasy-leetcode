class Solution:
    def nthUglyNumber(self, n: int) -> int:
        heap = [1]
        seen = {1}
        cur = 1
        for _ in range(n):
            cur = heappop(heap)  # the next smallest ugly number
            for f in (2, 3, 5):
                if cur * f not in seen:
                    seen.add(cur * f)
                    heappush(heap, cur * f)
        return cur
