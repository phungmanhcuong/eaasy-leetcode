class Solution:
    def maxRemoval(self, nums: List[int], queries: List[List[int]]) -> int:
        n = len(nums)
        q = sorted(queries)  # by start
        started = []  # negated right ends
        diff = [0] * (n + 1)
        cover = used = p = 0  # cover: queries in use that cover index i
        for i, x in enumerate(nums):
            cover += diff[i]
            while p < len(q) and q[p][0] <= i:
                heapq.heappush(started, -q[p][1])
                p += 1
            while cover < x:
                if not started or -started[0] < i:
                    return -1  # no query can still lower index i
                r = -heapq.heappop(started)  # the one that reaches furthest helps the most later
                cover += 1
                diff[r + 1] -= 1
                used += 1
        return len(queries) - used
