class Solution:
    def mostFrequentIDs(self, nums: List[int], freq: List[int]) -> List[int]:
        count = Counter()  # ID -> how many of it
        heap = []  # (-count, ID); old entries are skipped when they no longer match
        res = []
        for x, f in zip(nums, freq):
            count[x] += f
            heapq.heappush(heap, (-count[x], x))
            while heap and -heap[0][0] != count[heap[0][1]]:
                heapq.heappop(heap)  # this entry is out of date
            res.append(-heap[0][0] if heap else 0)  # the biggest count right now
        return res
