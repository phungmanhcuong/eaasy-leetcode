class Solution:
    def maximumSum(self, arr: List[int]) -> int:
        keep = best = arr[0]  # keep: best sum of a subarray ending here, nothing deleted
        deleted = -inf  # best sum ending here with exactly one element deleted (non-empty)
        for x in arr[1:]:
            # either the deletion happened earlier and x is appended, or x itself is the deleted element
            deleted = max(deleted + x, keep)
            keep = max(keep + x, x)
            best = max(best, keep, deleted)
        return best
