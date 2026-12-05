class Solution:
    def minimumCost(self, nums: List[int], k: int) -> int:
        have, refills = k, 0
        for x in nums:
            if have < x:
                need = (x - have + k - 1) // k  # just enough refills to cover x
                refills += need
                have += need * k
            have -= x
        return refills * (refills + 1) // 2 % (10**9 + 7)  # 1 + 2 + ... + refills
