class Solution:
    def findSubsequences(self, nums: List[int]) -> List[List[int]]:
        res = []
        cur = []

        def extend(start: int) -> None:
            """cur is a non-decreasing subsequence; choose its next element among the indices from start on."""
            if len(cur) >= 2:
                res.append(cur[:])
            used_here = set()  # values already tried as the next element at this depth
            for i in range(start, len(nums)):
                x = nums[i]
                if cur and x < cur[-1]:
                    continue  # would decrease
                if x in used_here:
                    continue  # an earlier index with the same value already produced these subsequences
                used_here.add(x)
                cur.append(x)
                extend(i + 1)
                cur.pop()

        extend(0)
        return res
