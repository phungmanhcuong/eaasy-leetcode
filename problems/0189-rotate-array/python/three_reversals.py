class Solution:
    def rotate(self, nums: List[int], k: int) -> None:
        def reverse(lo: int, hi: int) -> None:
            while lo < hi:
                nums[lo], nums[hi] = nums[hi], nums[lo]
                lo += 1
                hi -= 1

        n = len(nums)
        k %= n
        reverse(0, n - 1)  # the last k values are now in front, but backwards
        reverse(0, k - 1)  # put the front part in order
        reverse(k, n - 1)  # put the back part in order
