class Solution:
    def maxNumOfMarkedIndices(self, nums: List[int]) -> int:
        a = sorted(nums)
        n = len(a)
        pairs, j = 0, (n + 1) // 2  # partners come from the upper half
        for i in range(n // 2):
            while j < n and 2 * a[i] > a[j]:
                j += 1  # too small to pair with a[i]
            if j == n:
                break
            pairs += 1
            j += 1
        return 2 * pairs
