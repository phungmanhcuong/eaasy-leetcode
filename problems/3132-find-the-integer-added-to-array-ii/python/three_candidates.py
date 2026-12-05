class Solution:
    def minimumAddedInteger(self, nums1: List[int], nums2: List[int]) -> int:
        a, b = sorted(nums1), sorted(nums2)

        def fits(x: int) -> bool:
            """Is b equal to a + x after skipping exactly two numbers of a?"""
            j = skipped = 0
            for v in a:
                if j < len(b) and v + x == b[j]:
                    j += 1
                else:
                    skipped += 1
                    if skipped > 2:
                        return False
            return j == len(b)

        for i in (2, 1, 0):  # larger i gives a smaller x
            if fits(b[0] - a[i]):
                return b[0] - a[i]
        return 0  # never reached: some candidate always works
