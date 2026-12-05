class Solution:
    def minOperations(self, nums: List[int], target: int) -> int:
        if sum(nums) < target:
            return -1  # not enough in total
        count = [0] * 64  # count[b]: pieces of size 2^b
        for x in nums:
            count[x.bit_length() - 1] += 1
        ops = 0
        for b in range(31):
            if target >> b & 1:  # target needs a piece of size 2^b
                if count[b]:
                    count[b] -= 1
                else:
                    j = b + 1
                    while count[j] == 0:
                        j += 1  # the nearest bigger piece
                    ops += j - b  # halve it j - b times
                    count[j] -= 1
                    for t in range(b, j):
                        count[t] += 1  # one piece of each size 2^b..2^(j-1) is left after using one 2^b
            count[b + 1] += count[b] // 2  # unused small pieces add up to bigger ones
        return ops
