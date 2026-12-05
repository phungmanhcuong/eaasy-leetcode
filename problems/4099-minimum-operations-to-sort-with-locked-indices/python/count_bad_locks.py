class Solution:
    def minOperations(self, nums: List[int], locked: List[int], k: int) -> int:
        n = len(nums)
        bad, max_so_far = 0, 0  # bad: locked indices that must be unlocked
        for i, x in enumerate(nums):
            stays = x == i + 1 and max_so_far == i  # in place, and the values before it are exactly 1 .. i
            if locked[i] and not stays:
                bad += 1
            max_so_far = max(max_so_far, x)
        if bad > k:
            return -1
        tree = [0] * (n + 1)
        inversions = 0  # neighbour swaps needed to sort
        for x in reversed(nums):
            p = x - 1
            while p > 0:
                inversions += tree[p]  # smaller values to its right
                p -= p & -p
            p = x
            while p <= n:
                tree[p] += 1
                p += p & -p
        return inversions + bad
