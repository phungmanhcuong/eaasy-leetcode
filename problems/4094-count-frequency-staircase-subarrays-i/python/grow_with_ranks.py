class Solution:
    def countStaircase(self, nums: List[int]) -> int:
        total = 0
        for l in range(len(nums)):
            count, rank = {}, {}
            good = 0  # values whose count equals their rank
            for v in nums[l:]:
                if v not in count:
                    rank[v] = len(rank) + 1  # ranks follow the order of first appearance
                    count[v] = 0
                elif count[v] == rank[v]:
                    good -= 1
                count[v] += 1
                if count[v] > rank[v]:
                    break  # too many copies: it can never be fixed by growing
                if count[v] == rank[v]:
                    good += 1
                if good == len(rank):
                    total += 1  # counts are exactly 1, 2, ..., k
        return total
