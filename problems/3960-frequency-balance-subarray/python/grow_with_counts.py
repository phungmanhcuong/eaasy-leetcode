class Solution:
    def getLength(self, nums: List[int]) -> int:
        n, best = len(nums), 1
        for i in range(n):
            count = {}  # value -> copies in nums[i..j]
            same_count = Counter()  # copies -> how many values have that many
            for j in range(i, n):
                old = count.get(nums[j], 0)
                if old:
                    same_count[old] -= 1
                    if same_count[old] == 0:
                        del same_count[old]
                count[nums[j]] = old + 1
                same_count[old + 1] += 1
                if len(count) == 1:
                    ok = True  # one value only
                elif len(same_count) == 2:
                    lo, hi = sorted(same_count)
                    ok = hi == 2 * lo  # counts f and 2f, both present
                else:
                    ok = False
                if ok and j - i + 1 > best:
                    best = j - i + 1
        return best
