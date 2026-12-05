class Solution:
    def smallestRange(self, nums: List[List[int]]) -> List[int]:
        heap = [(lst[0], i, 0) for i, lst in enumerate(nums)]  # (value, list index, position in that list)
        heapify(heap)
        high = max(lst[0] for lst in nums)  # largest value among the current picks
        best = (heap[0][0], high)
        while True:
            low, i, pos = heap[0]  # the smallest pick: the range is [low, high]
            if high - low < best[1] - best[0]:
                best = (low, high)
            if pos + 1 == len(nums[i]):
                break  # this list has no larger element: the minimum cannot be raised any further
            nxt = nums[i][pos + 1]
            heapreplace(heap, (nxt, i, pos + 1))
            high = max(high, nxt)
        return list(best)
