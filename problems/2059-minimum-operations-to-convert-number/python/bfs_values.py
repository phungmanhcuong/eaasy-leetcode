class Solution:
    def minimumOperations(self, nums: List[int], start: int, goal: int) -> int:
        seen = {start}
        queue = deque([(start, 0)])
        while queue:
            x, steps = queue.popleft()
            for n in nums:
                for y in (x + n, x - n, x ^ n):
                    if y == goal:
                        return steps + 1  # reaching goal counts even outside 0..1000
                    if 0 <= y <= 1000 and y not in seen:
                        seen.add(y)  # outside the range no more operations are allowed
                        queue.append((y, steps + 1))
        return -1
