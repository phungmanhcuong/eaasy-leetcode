class Solution:
    def maximumStrength(self, nums: List[int], k: int) -> int:
        open_ = [-inf] * (k + 1)  # best total with subarray j still open
        done = [-inf] * (k + 1)  # best total with j subarrays finished
        done[0] = 0
        for x in nums:
            for j in range(k, 0, -1):  # high j first, so done[j - 1] is still from before x
                weight = (k - j + 1) * (1 if j % 2 else -1)
                best = max(open_[j], done[j - 1])  # keep going, or start subarray j here
                if best > -inf:
                    open_[j] = best + weight * x
                    done[j] = max(done[j], open_[j])  # subarray j may end at x
        return done[k]
