class Solution:
    def findScore(self, nums: List[int]) -> int:
        marked = [False] * (len(nums) + 1)
        score = 0
        for i in sorted(range(len(nums)), key=lambda i: (nums[i], i)):  # smallest, then leftmost
            if not marked[i]:
                score += nums[i]
                marked[i] = marked[i + 1] = True
                if i:
                    marked[i - 1] = True
        return score
