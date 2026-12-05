class Solution:
    def maximumMEX(self, nums: List[int]) -> List[int]:
        n = len(nums)
        suf_mex = [0] * (n + 1)  # MEX of nums[i:]
        present = [False] * (n + 2)
        mex = 0
        for i in range(n - 1, -1, -1):
            if nums[i] <= n:
                present[nums[i]] = True
            while present[mex]:
                mex += 1
            suf_mex[i] = mex
        res = []
        seen_at = [0] * (n + 2)  # which piece last saw each value (piece numbers start at 1)
        piece = i = 0
        while i < n:
            target = suf_mex[i]  # the best value this piece can have
            piece += 1
            if target == 0:
                res.append(0)  # nothing helps: take one number so more zeros follow
                i += 1
                continue
            have = 0  # distinct values below target seen in this piece
            while have < target:
                v = nums[i]
                i += 1
                if v < target and seen_at[v] != piece:
                    seen_at[v] = piece
                    have += 1
            res.append(target)
        return res
