class Solution:
    def findXSum(self, nums: List[int], k: int, x: int) -> List[int]:
        res = []
        for i in range(len(nums) - k + 1):
            count = Counter(nums[i:i + k])
            top = sorted(count.items(), key=lambda item: (-item[1], -item[0]))[:x]  # most frequent, then bigger value
            res.append(sum(v * c for v, c in top))
        return res
