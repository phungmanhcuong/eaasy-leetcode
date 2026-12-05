class Solution:
    def minAbsDifference(self, nums: List[int], goal: int) -> int:
        def sums(part: List[int]) -> List[int]:
            """All subset sums of part."""
            res = [0]
            for x in part:
                res += [s + x for s in res]  # add x to every smaller subset
            return res

        half = len(nums) // 2
        left, right = sums(nums[:half]), sorted(sums(nums[half:]))
        best = abs(goal)
        for a in left:
            i = bisect_left(right, goal - a)  # the best partner from the right half
            if i < len(right):
                best = min(best, abs(a + right[i] - goal))
            if i:
                best = min(best, abs(a + right[i - 1] - goal))
            if best == 0:
                break
        return best
