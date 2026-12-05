class Solution:
    def minKBitFlips(self, nums: List[int], k: int) -> int:
        starts = deque()  # start indices of the flips that still cover index i
        flips = 0
        for i, bit in enumerate(nums):
            if starts and starts[0] + k <= i:
                starts.popleft()  # expired
            if (bit + len(starts)) % 2 == 0:  # currently 0
                if i + k > len(nums):
                    return -1
                starts.append(i)
                flips += 1
        return flips
