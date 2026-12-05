class Solution:
    def findRelativeRanks(self, score: List[int]) -> List[str]:
        medals = ["Gold Medal", "Silver Medal", "Bronze Medal"]
        heap = [(-s, i) for i, s in enumerate(score)]  # the highest score on top
        heapify(heap)
        res = [""] * len(score)
        for rank in range(len(score)):
            _, i = heappop(heap)
            res[i] = medals[rank] if rank < 3 else str(rank + 1)
        return res
