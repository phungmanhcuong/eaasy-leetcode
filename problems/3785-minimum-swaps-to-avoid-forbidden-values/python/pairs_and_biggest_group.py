class Solution:
    def minSwaps(self, nums: List[int], forbidden: List[int]) -> int:
        n = len(nums)
        in_nums, in_forbidden = Counter(nums), Counter(forbidden)
        if any(c > n - in_forbidden[v] for v, c in in_nums.items()):
            return -1  # not enough allowed spots for this value
        bad_by_value = Counter(x for x, f in zip(nums, forbidden) if x == f)  # bad spots grouped by value
        bad = sum(bad_by_value.values())
        return max((bad + 1) // 2, max(bad_by_value.values(), default=0))  # pairs, unless one value dominates
