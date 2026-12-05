class Solution:
    def maxSumRangeQuery(self, nums: List[int], requests: List[List[int]]) -> int:
        n = len(nums)
        count = [0] * (n + 1)
        for start, end in requests:  # difference array: +1 at the start, -1 after the end
            count[start] += 1
            count[end + 1] -= 1
        covered = sorted(accumulate(count[:n]))  # how many requests cover each position
        total = sum(c * v for c, v in zip(covered, sorted(nums)))  # biggest number on the busiest position
        return total % 1_000_000_007
