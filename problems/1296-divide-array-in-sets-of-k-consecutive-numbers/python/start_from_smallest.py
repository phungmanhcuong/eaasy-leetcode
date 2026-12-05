class Solution:
    def isPossibleDivide(self, nums: List[int], k: int) -> bool:
        if len(nums) % k:
            return False
        count = Counter(nums)
        for start in sorted(count):
            groups = count[start]  # the smallest value left: every copy starts a group
            if groups == 0:
                continue
            for v in range(start, start + k):
                if count[v] < groups:
                    return False  # the run cannot be completed
                count[v] -= groups
        return True
