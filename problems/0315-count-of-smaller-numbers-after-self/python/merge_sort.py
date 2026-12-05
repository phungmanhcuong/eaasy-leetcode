class Solution:
    def countSmaller(self, nums: List[int]) -> List[int]:
        n = len(nums)
        count = [0] * n

        def sort(idx: List[int]) -> List[int]:
            """Sorts a list of indices by value, counting for each index the smaller values to its right."""
            if len(idx) <= 1:
                return idx
            mid = len(idx) // 2
            left, right = sort(idx[:mid]), sort(idx[mid:])
            merged = []
            j = 0
            for i in left:
                # move past every right-half element that is strictly smaller than the current left one
                while j < len(right) and nums[right[j]] < nums[i]:
                    merged.append(right[j])
                    j += 1
                count[i] += j  # all of them were to its right in the original order
                merged.append(i)
            merged.extend(right[j:])
            return merged

        sort(list(range(n)))
        return count
