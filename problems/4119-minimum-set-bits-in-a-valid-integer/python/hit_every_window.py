class Solution:
    def minSetBits(self, nums: List[int], k: int) -> int:
        BITS = 17
        FULL = (1 << BITS) - 1
        zeros = [0] * BITS  # how many numbers in the window lack bit b
        blocked = bytearray(1 << BITS)  # some window's AND lies entirely inside this set of bits
        for i, x in enumerate(nums):
            for b in range(BITS):
                if not x >> b & 1:
                    zeros[b] += 1
            if i >= k:
                old = nums[i - k]
                for b in range(BITS):
                    if not old >> b & 1:
                        zeros[b] -= 1
            if i >= k - 1:
                acc = sum(1 << b for b in range(BITS) if zeros[b] == 0)
                if acc == 0:
                    return -1  # y & 0 is always 0
                blocked[acc] = 1
        for b in range(BITS):  # spread "contains a window's AND" to every superset
            bit = 1 << b
            for s in range(FULL + 1):
                if s & bit and blocked[s ^ bit]:
                    blocked[s] = 1
        return min(bin(y).count("1") for y in range(1, FULL + 1) if not blocked[FULL ^ y])  # every window shares a bit with y
