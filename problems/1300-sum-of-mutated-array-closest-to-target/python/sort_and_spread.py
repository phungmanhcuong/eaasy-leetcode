class Solution:
    def findBestValue(self, arr: List[int], target: int) -> int:
        a = sorted(arr)
        n = len(a)

        def capped_sum(cap: int) -> int:
            return sum(min(x, cap) for x in a)

        remaining = target
        for i, x in enumerate(a):
            left = n - i  # values a[i:] would all be capped
            if x * left >= remaining:
                # an even share of the budget fits under x: the best cap is the share rounded down or up
                low = remaining // left
                if abs(capped_sum(low) - target) <= abs(capped_sum(low + 1) - target):
                    return low  # on a tie the smaller cap wins
                return low + 1
            remaining -= x  # x stays as it is
        return a[-1]  # even without any cap the sum is below the target
