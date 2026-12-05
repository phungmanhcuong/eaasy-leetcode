class Solution:
    def circularArrayLoop(self, nums: List[int]) -> bool:
        n = len(nums)
        seen_by = [0] * n  # 0: untouched; otherwise the (1-based) start whose walk visited the cell
        for start in range(n):
            if seen_by[start]:
                continue  # already explored from an earlier start: nothing new can be found
            tag = start + 1
            cur = start
            forward = nums[start] > 0
            while seen_by[cur] == 0 and (nums[cur] > 0) == forward:
                seen_by[cur] = tag
                nxt = (cur + nums[cur]) % n
                if nxt == cur:
                    break  # a cycle of length 1 does not count
                cur = nxt
            # the walk returned to a cell of this same walk, still in the same direction, and not by a self-loop
            if seen_by[cur] == tag and (nums[cur] > 0) == forward and (cur + nums[cur]) % n != cur:
                return True
        return False
