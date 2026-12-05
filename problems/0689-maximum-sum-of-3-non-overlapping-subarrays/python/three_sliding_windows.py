class Solution:
    def maxSumOfThreeSubarrays(self, nums: List[int], k: int) -> List[int]:
        # sums of three adjacent windows starting at i, i + k, i + 2k
        s1, s2, s3 = sum(nums[:k]), sum(nums[k:2 * k]), sum(nums[2 * k:3 * k])
        best1, at1 = s1, 0  # best single window ending before the second window
        best12, at12 = s1 + s2, (0, k)  # best pair of windows ending before the third window
        best123, res = s1 + s2 + s3, [0, k, 2 * k]
        for i in range(1, len(nums) - 3 * k + 1):
            s1 += nums[i + k - 1] - nums[i - 1]
            s2 += nums[i + 2 * k - 1] - nums[i + k - 1]
            s3 += nums[i + 3 * k - 1] - nums[i + 2 * k - 1]
            if s1 > best1:
                best1, at1 = s1, i
            if best1 + s2 > best12:
                best12, at12 = best1 + s2, (at1, i + k)
            if best12 + s3 > best123:
                best123, res = best12 + s3, [at12[0], at12[1], i + 2 * k]
        return res
