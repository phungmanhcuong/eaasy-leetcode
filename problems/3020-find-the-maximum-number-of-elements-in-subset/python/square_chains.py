class Solution:
    def maximumLength(self, nums: List[int]) -> int:
        count = Counter(nums)
        ones = count[1]
        best = ones if ones % 2 else max(ones - 1, 0)  # an odd number of 1s
        for x in count:
            if x == 1:
                continue
            length, v = 0, x
            while count[v] >= 2:  # a pair on this level: one each side
                length += 2
                v *= v
            length += 1 if count[v] >= 1 else -1  # the top; without it, reuse the last pair's copy
            best = max(best, length)
        return best
