class Solution:
    def minKBitFlips(self, nums: List[int], k: int) -> int:
        n = len(nums)
        starts_here = [False] * n  # a flip of length k starts at this index
        active = flips = 0  # active: parity of the number of flips covering the current index
        for i, bit in enumerate(nums):
            if i >= k and starts_here[i - k]:
                active ^= 1  # that flip no longer reaches index i
            if bit ^ active == 0:  # the bit is 0 right now: only a flip starting here can fix it
                if i + k > n:
                    return -1
                starts_here[i] = True
                active ^= 1
                flips += 1
        return flips
