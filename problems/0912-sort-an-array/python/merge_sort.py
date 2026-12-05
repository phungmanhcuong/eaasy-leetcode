class Solution:
    def sortArray(self, nums: List[int]) -> List[int]:
        def sort(a: List[int]) -> List[int]:
            if len(a) <= 1:
                return a
            mid = len(a) // 2
            left, right = sort(a[:mid]), sort(a[mid:])
            merged = []
            i = j = 0
            while i < len(left) and j < len(right):
                if left[i] <= right[j]:  # <= keeps equal elements in order (stable)
                    merged.append(left[i])
                    i += 1
                else:
                    merged.append(right[j])
                    j += 1
            merged.extend(left[i:])
            merged.extend(right[j:])
            return merged

        return sort(nums)
