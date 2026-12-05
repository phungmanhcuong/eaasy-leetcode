class Solution:
    def gcdValues(self, nums: List[int], queries: List[int]) -> List[int]:
        top = max(nums)
        have = [0] * (top + 1)
        for x in nums:
            have[x] += 1
        exact = [0] * (top + 1)  # pairs whose gcd is exactly g
        for g in range(top, 0, -1):
            m = sum(have[g::g])  # numbers that are multiples of g
            exact[g] = m * (m - 1) // 2 - sum(exact[2 * g::g])  # minus the pairs with a bigger gcd
        pre = list(accumulate(exact))  # pre[g]: pairs with gcd at most g
        return [bisect_right(pre, q) for q in queries]  # the first g whose count passes position q
