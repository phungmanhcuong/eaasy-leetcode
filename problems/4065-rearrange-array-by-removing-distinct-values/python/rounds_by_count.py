class Solution:
    def rearrangeArray(self, nums: List[int]) -> List[int]:
        count = Counter(nums)
        values = sorted(count)
        ans = []
        for t in range(max(count.values())):
            ans.extend(v for v in values if count[v] > t)  # v still has a copy in round t
        return ans
