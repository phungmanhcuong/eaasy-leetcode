class Solution:
    def maxEqualAdjacentPairs(self, nums: List[int]) -> int:
        equal = 0
        pair_count = Counter()  # neighbours with two different values, as an unordered pair
        for a, b in zip(nums, nums[1:]):
            if a == b:
                equal += 1
            else:
                pair_count[(min(a, b), max(a, b))] += 1
        return equal + max(pair_count.values(), default=0)  # replace one value of the best pair with the other
