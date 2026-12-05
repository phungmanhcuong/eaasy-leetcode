class Solution:
    def maximumSum(self, nums: List[int]) -> int:
        best = {}  # digit sum -> the largest number seen with it
        answer = -1
        for x in nums:
            s = sum(map(int, str(x)))
            if s in best:
                answer = max(answer, best[s] + x)  # pair with the largest earlier one in this group
            best[s] = max(best.get(s, 0), x)
        return answer
