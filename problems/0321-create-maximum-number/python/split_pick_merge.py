class Solution:
    def maxNumber(self, nums1: List[int], nums2: List[int], k: int) -> List[int]:
        def pick(nums: List[int], length: int) -> List[int]:
            """The largest subsequence of the given length (problem 402 / 1673, for the maximum)."""
            stack = []
            drop = len(nums) - length  # how many digits may still be thrown away
            for x in nums:
                while stack and stack[-1] < x and drop > 0:
                    stack.pop()
                    drop -= 1
                stack.append(x)
            return stack[:length]  # the surplus at the end is the rest of the digits to drop

        def merge(a: List[int], b: List[int]) -> List[int]:
            """The largest interleaving: always take from the sequence whose remaining part is larger."""
            res = []
            i = j = 0
            while i < len(a) or j < len(b):
                if a[i:] > b[j:]:  # list comparison is dictionary order; a longer list wins a tie
                    res.append(a[i])
                    i += 1
                else:
                    res.append(b[j])
                    j += 1
            return res

        m, n = len(nums1), len(nums2)
        best = []
        for i in range(max(0, k - n), min(k, m) + 1):  # take i digits from nums1 and k - i from nums2
            cand = merge(pick(nums1, i), pick(nums2, k - i))
            if cand > best:
                best = cand
        return best
