class Solution:
    def minimumSubarrayLength(self, nums: List[int], k: int) -> int:
        bits = [0] * 31  # how many numbers in the window have each bit

        def change(x: int, d: int) -> None:
            for b in range(31):
                if x >> b & 1:
                    bits[b] += d

        def or_of() -> int:
            return sum(1 << b for b in range(31) if bits[b])

        best = inf
        left = 0
        for right, x in enumerate(nums):
            change(x, 1)
            while left <= right and or_of() >= k:
                best = min(best, right - left + 1)
                change(nums[left], -1)  # try a shorter window
                left += 1
        return -1 if best == inf else best
