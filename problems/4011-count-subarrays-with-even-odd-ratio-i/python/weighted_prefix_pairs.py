class Solution:
    def countRatioSubarrays(self, nums: List[int], a: int, b: int) -> int:
        pre = list(accumulate((b if x % 2 == 0 else -a for x in nums), initial=0))  # even: +b, odd: -a
        n = len(nums)
        return sum(1 for i in range(n) for j in range(i + 1, n + 1) if pre[j] <= pre[i])  # b * evens <= a * odds
