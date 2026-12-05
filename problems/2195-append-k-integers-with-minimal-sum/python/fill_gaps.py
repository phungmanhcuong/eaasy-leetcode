class Solution:
    def minimalKSum(self, nums: List[int], k: int) -> int:
        total, nxt = 0, 1  # nxt: the smallest number not considered yet
        for x in sorted(set(nums)):
            if k == 0:
                break
            take = min(k, x - nxt)  # free numbers nxt .. x - 1
            if take > 0:
                total += (nxt + nxt + take - 1) * take // 2  # sum of a run of consecutive numbers
                k -= take
            nxt = x + 1
        return total + (nxt + nxt + k - 1) * k // 2  # the rest comes after the largest number
