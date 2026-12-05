class Solution:
    def countMatchingSubarrays(self, nums: List[int], pattern: List[int]) -> int:
        m = len(pattern)
        fail = [0] * m  # KMP failure function of the pattern
        j = 0
        for i in range(1, m):
            while j and pattern[i] != pattern[j]:
                j = fail[j - 1]
            if pattern[i] == pattern[j]:
                j += 1
            fail[i] = j
        count = j = 0
        for a, b in zip(nums, nums[1:]):
            step = (b > a) - (b < a)  # up = 1, same = 0, down = -1
            while j and step != pattern[j]:
                j = fail[j - 1]
            if step == pattern[j]:
                j += 1
            if j == m:
                count += 1
                j = fail[j - 1]
        return count
