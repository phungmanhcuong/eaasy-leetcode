class Solution:
    def sortableIntegers(self, nums: List[int]) -> int:
        n = len(nums)
        target = sorted(nums)

        def works(k: int) -> bool:
            for start in range(0, n, k):
                block = nums[start:start + k]
                drops = [t for t in range(k) if block[t] > block[(t + 1) % k]]  # reading the block in a circle
                if len(drops) > 1:
                    return False  # not a rotation of a sorted block
                after = (drops[0] + 1) % k if drops else 0  # where the block's smallest run begins
                if block[after:] + block[:after] != target[start:start + k]:
                    return False  # wrong numbers for this block
            return True

        return sum(k for k in range(1, n + 1) if n % k == 0 and works(k))
