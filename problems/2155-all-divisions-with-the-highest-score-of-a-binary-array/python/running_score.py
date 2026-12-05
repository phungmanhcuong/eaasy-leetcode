class Solution:
    def maxScoreIndices(self, nums: List[int]) -> List[int]:
        score = sum(nums)  # split at 0: everything is on the right, so the score counts the 1s
        scores = [score]
        for x in nums:
            score += 1 if x == 0 else -1  # x moves from the right part to the left part
            scores.append(score)
        best = max(scores)
        return [i for i, s in enumerate(scores) if s == best]
