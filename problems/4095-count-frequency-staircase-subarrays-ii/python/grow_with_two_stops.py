class Solution:
    def countStaircase(self, nums: List[int]) -> int:
        n, total = len(nums), 0
        count = [0] * 100_001
        rank = [0] * 100_001
        for l in range(n):
            distinct = good = 0  # good: values whose count equals their rank
            r = l
            while r < n:
                v = nums[r]
                r += 1
                if count[v] == 0:
                    distinct += 1
                    rank[v] = distinct  # ranks follow the order of first appearance
                    if distinct * (distinct + 1) // 2 > n - l:
                        break  # a staircase with this many values cannot fit any more
                elif count[v] == rank[v]:
                    good -= 1
                count[v] += 1
                if count[v] > rank[v]:
                    break  # too many copies: it can never be fixed by growing
                if count[v] == rank[v]:
                    good += 1
                if good == distinct:
                    total += 1  # counts are exactly 1, 2, ..., k
            for i in range(l, r):
                count[nums[i]] = 0  # reset what this start touched
        return total
