class Solution:
    def specialTriplets(self, nums: List[int]) -> int:
        left, right = Counter(), Counter(nums)
        total = 0
        for x in nums:
            right[x] -= 1  # x is the middle now, not on the right
            total += left[2 * x] * right[2 * x]
            left[x] += 1
        return total % (10**9 + 7)
