class Solution:
    def maximumScore(self, nums: List[int], s: str) -> int:
        heap, score = [], 0  # negated values of positions reached so far
        for x, ch in zip(nums, s):
            heapq.heappush(heap, -x)
            if ch == "1":
                score -= heapq.heappop(heap)  # this '1' settles on the best free spot so far
        return score
