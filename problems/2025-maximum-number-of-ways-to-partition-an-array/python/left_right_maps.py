class Solution:
    def waysToPartition(self, nums: List[int], k: int) -> int:
        prefix = list(accumulate(nums))
        total = prefix[-1]
        left = Counter()  # splits that end before the changed index
        right = Counter(2 * prefix[p] - total for p in range(len(nums) - 1))  # splits at or after it
        best = right[0]  # no change at all
        for i, x in enumerate(nums):  # change nums[i] to k
            d = k - x
            # a split before i keeps its prefix (needs value d); one at or after i gains d too (needs -d)
            best = max(best, left[d] + right[-d])
            if i < len(nums) - 1:  # the split after index i now lies before the next changed index
                key = 2 * prefix[i] - total
                right[key] -= 1
                left[key] += 1
        return best
