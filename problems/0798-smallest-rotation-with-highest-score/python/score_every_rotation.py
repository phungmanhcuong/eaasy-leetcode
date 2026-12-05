class Solution:
    def bestRotation(self, nums: List[int]) -> int:
        n = len(nums)
        best, best_score = 0, -1
        for k in range(n):
            # after rotating by k, index j holds nums[(j + k) % n]
            score = sum(nums[(j + k) % n] <= j for j in range(n))
            if score > best_score:
                best, best_score = k, score
        return best
