class Solution:
    def reversePairs(self, nums: List[int]) -> int:
        ordered = sorted(nums)  # ranks 1..n by position in this list
        n = len(nums)
        tree = [0] * (n + 1)
        count = 0
        for j, x in enumerate(nums):
            # earlier elements greater than 2 * x: all earlier ones minus those <= 2 * x
            at_most = bisect_right(ordered, 2 * x)
            seen = 0
            i = at_most
            while i > 0:
                seen += tree[i]
                i -= i & -i
            count += j - seen
            i = bisect_left(ordered, x) + 1
            while i <= n:  # record x
                tree[i] += 1
                i += i & -i
        return count
