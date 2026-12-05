class Solution:
    def maxSelectedElements(self, nums: List[int]) -> int:
        longest = defaultdict(int)  # longest run of consecutive values ending at v
        best = 0
        for x in sorted(nums):
            up = longest[x] + 1  # use x as x + 1 (read before x is updated)
            stay = longest[x - 1] + 1  # use x as x
            longest[x + 1] = max(longest[x + 1], up)
            longest[x] = max(longest[x], stay)
            best = max(best, up, stay)
        return best
