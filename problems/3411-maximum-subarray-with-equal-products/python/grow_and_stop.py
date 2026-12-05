class Solution:
    def maxLength(self, nums: List[int]) -> int:
        cap = 2520 * 10  # the largest possible lcm times the largest possible gcd
        best = 0
        for i in range(len(nums)):
            prod, g, l = 1, 0, 1
            for j in range(i, len(nums)):
                prod *= nums[j]
                g = gcd(g, nums[j])
                l = l // gcd(l, nums[j]) * nums[j]
                if prod > cap:
                    break  # the product only grows from here
                if prod == l * g:
                    best = max(best, j - i + 1)
        return best
