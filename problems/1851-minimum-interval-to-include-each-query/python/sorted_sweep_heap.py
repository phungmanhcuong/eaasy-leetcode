class Solution:
    def minInterval(self, intervals: List[List[int]], queries: List[int]) -> List[int]:
        iv = sorted(intervals)
        heap = []  # (size, right end), smallest first
        res = [-1] * len(queries)
        nxt = 0
        for qi in sorted(range(len(queries)), key=queries.__getitem__):
            q = queries[qi]
            while nxt < len(iv) and iv[nxt][0] <= q:  # intervals that have started
                left, right = iv[nxt]
                heapq.heappush(heap, (right - left + 1, right))
                nxt += 1
            while heap and heap[0][1] < q:
                heapq.heappop(heap)  # ended before q, and later queries are even bigger
            if heap:
                res[qi] = heap[0][0]
        return res
