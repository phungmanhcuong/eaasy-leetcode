class Solution:
    def maximumLength(self, nums: List[int], k: int) -> int:
        by_value = defaultdict(lambda: [0] * (k + 1))  # value -> longest ending with it, per change count
        best = [0] * (k + 1)  # longest ending with any value, per change count
        for x in nums:
            mine = by_value[x]
            for j in range(k, -1, -1):  # high j first, so best[j - 1] is still from before x
                length = mine[j] + 1  # continue a subsequence that already ends with x
                if j:
                    length = max(length, best[j - 1] + 1)  # follow a different value: one more change
                mine[j] = length
                best[j] = max(best[j], length)
        return best[k]
