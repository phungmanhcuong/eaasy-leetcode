class Solution:
    def minOperations(self, nums: List[int]) -> List[int]:
        top = max(nums)
        pals = [v for v in range(1, 2 * top + 2) if bin(v)[2:] == bin(v)[2:][::-1]]  # past the largest input
        res = []
        for x in nums:
            i = bisect_left(pals, x)  # first palindrome >= x
            best = pals[i] - x
            if i > 0:
                best = min(best, x - pals[i - 1])  # or the one just below
            res.append(best)
        return res
