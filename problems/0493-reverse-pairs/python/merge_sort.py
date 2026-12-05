class Solution:
    def reversePairs(self, nums: List[int]) -> int:
        def sort(a: List[int]) -> Tuple[List[int], int]:
            """Returns the sorted list and the number of pairs i < j in it with a[i] > 2 * a[j]."""
            if len(a) <= 1:
                return a, 0
            mid = len(a) // 2
            left, c1 = sort(a[:mid])
            right, c2 = sort(a[mid:])
            count = c1 + c2
            # both halves are sorted: for a growing left element, the qualifying right elements form a growing prefix
            j = 0
            for x in left:
                while j < len(right) and x > 2 * right[j]:
                    j += 1
                count += j
            return sorted(left + right), count  # two sorted runs: Timsort merges them in linear time

        return sort(nums)[1]
