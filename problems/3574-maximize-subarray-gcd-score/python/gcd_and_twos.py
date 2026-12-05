class Solution:
    def maxGCDScore(self, nums: List[int], k: int) -> int:
        twos = [(x & -x).bit_length() - 1 for x in nums]  # how many times 2 divides each number
        best = 0
        for i in range(len(nums)):
            g, low, low_count = 0, inf, 0
            for j in range(i, len(nums)):
                g = gcd(g, nums[j])
                if twos[j] < low:
                    low, low_count = twos[j], 1  # a new smallest power of 2
                elif twos[j] == low:
                    low_count += 1
                score = (j - i + 1) * g * (2 if low_count <= k else 1)  # doubling them doubles the gcd
                best = max(best, score)
        return best
