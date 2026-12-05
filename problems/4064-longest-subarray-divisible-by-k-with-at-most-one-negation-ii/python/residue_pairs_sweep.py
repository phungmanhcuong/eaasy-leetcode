class Solution:
    def longestSubarray(self, nums: List[int], k: int) -> int:
        n = len(nums)
        res = [0] * (n + 1)  # prefix sums mod k
        for i, x in enumerate(nums):
            res[i + 1] = (res[i] + x) % k
        first, last = {}, {}
        for i, r in enumerate(res):
            first.setdefault(r, i)
            last[r] = i
        present = list(first)  # residues that appear
        best = max(last[r] - first[r] for r in present)  # divisible without any change
        nearest = [n + 1] * k  # nearest index m >= current start with 2 * nums[m] mod k = c
        pos = n - 1
        for a in sorted(present, key=lambda r: -first[r]):  # starts from right to left
            start = first[a]
            while pos >= start:
                nearest[2 * nums[pos] % k] = pos
                pos -= 1
            for b in present:
                end = last[b]  # the subarray is nums[start .. end - 1]
                if end - start > best and nearest[(b - a) % k] <= end - 1:  # some element inside can be negated
                    best = end - start
        return best
