class Solution:
    def searchRange(self, nums: List[int], target: int) -> List[int]:
        def find(leftmost: bool) -> int:
            lo, hi = 0, len(nums) - 1
            found = -1
            while lo <= hi:
                mid = (lo + hi) // 2
                if nums[mid] < target:
                    lo = mid + 1
                elif nums[mid] > target:
                    hi = mid - 1
                else:
                    found = mid  # a hit: remember it and keep looking on the wanted side
                    if leftmost:
                        hi = mid - 1
                    else:
                        lo = mid + 1
            return found

        return [find(True), find(False)]
