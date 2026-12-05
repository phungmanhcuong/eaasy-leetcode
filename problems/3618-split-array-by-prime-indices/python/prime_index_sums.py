class Solution:
    def splitArray(self, nums: List[int]) -> int:
        n = len(nums)
        prime = [False, False] + [True] * max(0, n - 2)
        for i in range(2, int(n ** 0.5) + 1):
            if prime[i]:
                prime[i * i::i] = [False] * len(prime[i * i::i])
        return abs(sum(x if prime[i] else -x for i, x in enumerate(nums)))  # prime index: group A
