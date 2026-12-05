class Solution:
    def findSubsequences(self, nums: List[int]) -> List[List[int]]:
        n = len(nums)
        found = set()
        for mask in range(1, 1 << n):
            seq = tuple(nums[i] for i in range(n) if mask >> i & 1)
            if len(seq) >= 2 and all(seq[k] <= seq[k + 1] for k in range(len(seq) - 1)):
                found.add(seq)  # the set removes equal sequences chosen from different indices
        return [list(seq) for seq in found]
