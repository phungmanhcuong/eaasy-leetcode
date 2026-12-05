class Solution:
    def containsDuplicate(self, nums: List[int]) -> bool:
        a = sorted(nums)
        return any(a[i] == a[i - 1] for i in range(1, len(a)))  # equal values are neighbours after sorting
