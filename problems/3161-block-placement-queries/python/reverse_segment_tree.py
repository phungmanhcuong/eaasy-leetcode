class Solution:
    def getResults(self, queries: List[List[int]]) -> List[bool]:
        size = max(q[1] for q in queries) + 1
        tree = [0] * (2 * size)  # bottom-up segment tree: max of "free space ending at this obstacle"

        def set_value(pos: int, val: int) -> None:
            pos += size
            tree[pos] = val
            while pos > 1:
                pos //= 2
                tree[pos] = max(tree[2 * pos], tree[2 * pos + 1])

        def max_upto(x: int) -> int:
            """Largest value among positions 0..x."""
            lo, hi, best = size, x + size + 1, 0
            while lo < hi:
                if lo & 1:
                    best = max(best, tree[lo])
                    lo += 1
                if hi & 1:
                    hi -= 1
                    best = max(best, tree[hi])
                lo //= 2
                hi //= 2
            return best

        obstacles = sorted({0} | {q[1] for q in queries if q[0] == 1})  # every obstacle that will ever exist
        for a, b in zip(obstacles, obstacles[1:]):
            set_value(b, b - a)  # free space just before b
        answers = []
        for q in reversed(queries):  # backwards: obstacles disappear
            x = q[1]
            i = bisect_left(obstacles, x)
            if q[0] == 1:
                before = obstacles[i - 1]
                if i + 1 < len(obstacles):
                    after = obstacles[i + 1]
                    set_value(after, after - before)  # two gaps merge
                set_value(x, 0)
                obstacles.pop(i)
            else:
                last = obstacles[bisect_right(obstacles, x) - 1]
                space = max(max_upto(x), x - last)  # a full gap, or the part up to x
                answers.append(space >= q[2])
        return answers[::-1]
