class Solution:
    def splitArraySameAverage(self, nums: List[int]) -> bool:
        n, total = len(nums), sum(nums)
        if n == 1:
            return False
        shifted = [x * n - total for x in nums]  # a part has the right average iff its shifted sum is 0
        mid = n // 2

        def subset_sums(values: List[int]) -> List[int]:
            """sums[mask] for every subset of values."""
            sums = [0] * (1 << len(values))
            for i, v in enumerate(values):
                bit = 1 << i
                for mask in range(bit):
                    sums[mask | bit] = sums[mask] + v
            return sums

        left = subset_sums(shifted[:mid])
        right = subset_sums(shifted[mid:])
        # a non-empty subset inside one half (the other half is then part of its non-empty complement)
        if any(s == 0 for s in left[1:]) or any(s == 0 for s in right[1:]):
            return True
        # one non-empty proper subset from each side; excluding the full halves avoids taking everything
        left_proper = set(left[1:-1])
        return any(-s in left_proper for s in right[1:-1])
