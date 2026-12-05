class Solution:
    def getFinalState(self, nums: List[int], k: int, multiplier: int) -> List[int]:
        mod = 1_000_000_007
        if multiplier == 1:
            return nums[:]  # nothing ever changes
        n = len(nums)
        biggest = max(nums)
        heap = [(x, i) for i, x in enumerate(nums)]
        heapq.heapify(heap)
        # phase 1: until even the smallest number would pass the largest after one more multiplication
        while k and heap[0][0] * multiplier <= biggest:
            x, i = heapq.heappop(heap)
            heapq.heappush(heap, (x * multiplier, i))
            k -= 1
        # phase 2: the order no longer changes; operations go round the numbers
        rounds, extra = divmod(k, n)
        res = [0] * n
        for t, (x, i) in enumerate(sorted(heap)):  # the current order, smallest first
            res[i] = x % mod * pow(multiplier, rounds + (t < extra), mod) % mod
        return res
