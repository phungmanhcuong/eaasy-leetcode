class Solution:
    def numTriplets(self, nums1: List[int], nums2: List[int]) -> int:
        def count(a: List[int], b: List[int]) -> int:
            """Triplets with the square from `a` and the pair from `b`."""
            total = 0
            for x in a:
                square = x * x
                seen = Counter()  # values of b met so far
                for y in b:
                    if square % y == 0:
                        total += seen[square // y]  # earlier partners z with y * z = x * x
                    seen[y] += 1
            return total

        return count(nums1, nums2) + count(nums2, nums1)
