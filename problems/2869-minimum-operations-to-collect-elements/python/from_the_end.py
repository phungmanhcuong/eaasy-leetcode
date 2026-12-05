class Solution:
    def minOperations(self, nums: List[int], k: int) -> int:
        need = set(range(1, k + 1))  # values 1..k not collected yet
        for taken, x in enumerate(reversed(nums), start=1):
            need.discard(x)
            if not need:
                return taken
        return -1  # cannot happen: the input always contains 1..k
