class Solution:
    def lastVisitedIntegers(self, nums: List[int]) -> List[int]:
        seen, res = [], []  # seen: positive numbers, in the order seen
        run = 0  # how many -1 in a row so far
        for x in nums:
            if x == -1:
                run += 1
                res.append(seen[-run] if run <= len(seen) else -1)  # look run places back
            else:
                seen.append(x)
                run = 0
        return res
