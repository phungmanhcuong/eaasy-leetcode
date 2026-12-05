class Solution:
    def minDistinctFreqPair(self, nums: List[int]) -> List[int]:
        count = Counter(nums)
        values = sorted(count)
        for i, x in enumerate(values):
            for y in values[i + 1:]:
                if count[y] != count[x]:
                    return [x, y]  # smallest x, then smallest y
        return [-1, -1]
