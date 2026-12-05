class Solution:
    def circularArrayLoop(self, nums: List[int]) -> bool:
        nums = nums[:]
        n = len(nums)

        def step(i: int, forward: bool) -> int:
            """The next index, or -1 if the move is not allowed (other direction, dead cell, or a self-loop)."""
            if nums[i] == 0 or (nums[i] > 0) != forward:
                return -1
            nxt = (i + nums[i]) % n
            return -1 if nxt == i else nxt

        for start in range(n):
            if nums[start] == 0:
                continue  # known dead
            forward = nums[start] > 0
            slow = fast = start
            while True:
                slow = step(slow, forward)
                fast = step(fast, forward)
                if fast != -1:
                    fast = step(fast, forward)
                if slow == -1 or fast == -1:
                    break  # the path changes direction or hits a self-loop: no valid cycle from here
                if slow == fast:
                    return True
            # every cell on this path leads nowhere: zero them so later starts stop at once
            cur = start
            while nums[cur] != 0 and (nums[cur] > 0) == forward:
                nxt = (cur + nums[cur]) % n
                nums[cur] = 0
                cur = nxt
        return False
