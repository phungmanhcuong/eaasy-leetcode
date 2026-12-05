class Solution:
    def sumImbalanceNumbers(self, nums: List[int]) -> int:
        n = len(nums)
        total = 0
        for i in range(n):
            has = [False] * (n + 2)  # values are 1..n
            has[nums[i]] = True
            gaps = 0  # the imbalance of nums[i..j]
            for j in range(i + 1, n):
                x = nums[j]
                if not has[x]:
                    gaps += 1 - has[x - 1] - has[x + 1]  # a new value opens or closes gaps
                    has[x] = True
                total += gaps
        return total
