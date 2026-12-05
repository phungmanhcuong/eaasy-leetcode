class Solution:
    def sumOddLengthSubarrays(self, arr: List[int]) -> int:
        n = len(arr)
        # (i + 1) * (n - i) subarrays contain arr[i]; half of them (rounded up) have odd length
        return sum(x * (((i + 1) * (n - i) + 1) // 2) for i, x in enumerate(arr))
