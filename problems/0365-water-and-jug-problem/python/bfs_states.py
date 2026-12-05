class Solution:
    def canMeasureWater(self, x: int, y: int, target: int) -> bool:
        seen = {(0, 0)}
        queue = deque([(0, 0)])
        while queue:
            a, b = queue.popleft()
            if a == target or b == target or a + b == target:
                return True
            ab = min(a, y - b)  # amount that can be poured from jug 1 into jug 2
            ba = min(b, x - a)  # and from jug 2 into jug 1
            for state in (
                (x, b), (a, y),  # fill one jug
                (0, b), (a, 0),  # empty one jug
                (a - ab, b + ab), (a + ba, b - ba),  # pour one into the other
            ):
                if state not in seen:
                    seen.add(state)
                    queue.append(state)
        return False
