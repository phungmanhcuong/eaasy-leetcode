class Solution:
    def minSwaps(self, nums: List[int]) -> int:
        n = len(nums)
        evens = [i for i, x in enumerate(nums) if x % 2 == 0]  # where the even numbers are now
        if abs(2 * len(evens) - n) > 1:
            return -1  # cannot alternate
        costs = []
        for start in (0, 1):  # even numbers on spots start, start + 2, ...
            if (n - start + 1) // 2 == len(evens):
                costs.append(sum(abs(p - (start + 2 * k)) for k, p in enumerate(evens)))  # k-th even to k-th slot
        return min(costs)
