class Solution:
    def maxSumTwoNoOverlap(self, nums: List[int], firstLen: int, secondLen: int) -> int:
        prefix = list(accumulate(nums, initial=0))

        def best(left: int, right: int) -> int:
            """Best total with a window of length `left` entirely before a window of length `right`."""
            best_left = result = 0
            for end in range(left + right, len(prefix)):
                right_start = end - right
                # the left window may end anywhere up to the start of the current right window
                best_left = max(best_left, prefix[right_start] - prefix[right_start - left])
                result = max(result, best_left + prefix[end] - prefix[right_start])
            return result

        return max(best(firstLen, secondLen), best(secondLen, firstLen))
