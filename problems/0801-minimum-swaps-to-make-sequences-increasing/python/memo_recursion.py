class Solution:
    def minSwap(self, nums1: List[int], nums2: List[int]) -> int:
        n = len(nums1)

        @cache
        def solve(i: int, prev_swapped: bool) -> float:
            """Fewest swaps for positions i.. given whether position i - 1 was swapped."""
            if i == n:
                return 0
            prev_a, prev_b = nums1[i - 1], nums2[i - 1]  # the values that actually precede position i
            if prev_swapped:
                prev_a, prev_b = prev_b, prev_a
            best = inf
            if prev_a < nums1[i] and prev_b < nums2[i]:
                best = min(best, solve(i + 1, False))  # keep position i
            if prev_a < nums2[i] and prev_b < nums1[i]:
                best = min(best, 1 + solve(i + 1, True))  # swap position i
            return best

        return min(solve(1, False), 1 + solve(1, True))
