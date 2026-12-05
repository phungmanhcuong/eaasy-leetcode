class Solution:
    def minOrAfterOperations(self, nums: List[int], k: int) -> int:
        answer = mask = 0  # mask: bits we are trying to make 0 in the result
        for b in range(29, -1, -1):
            mask |= 1 << b
            merges, cur = 0, -1  # cur: AND of the current group, on the masked bits
            for x in nums:
                cur &= x & mask
                if cur:
                    merges += 1  # this number must be merged into the group
                else:
                    cur = -1  # the group reached 0: start a new one
            if merges > k:
                answer |= 1 << b  # too expensive: this bit stays 1
                mask ^= 1 << b  # and stops being a goal
        return answer
