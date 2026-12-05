class Solution:
    def bestRotation(self, nums: List[int]) -> int:
        n = len(nums)
        change = [1] * n  # each step moves one element from index 0 to index n - 1, where it always scores
        for i, x in enumerate(nums):
            # rotating by k moves nums[i] to index (i - k) mod n; it stops scoring when that index drops
            # below nums[i], i.e. at k = i - nums[i] + 1 (mod n)
            change[(i - x + 1) % n] -= 1
        # prefix sums give the score of every rotation up to a common offset
        scores = list(accumulate(change))
        return scores.index(max(scores))  # the first maximum: the smallest k
