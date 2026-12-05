class Solution:
    def minInteger(self, num: str, k: int) -> str:
        n = len(num)
        tree = [0] * (n + 1)  # Fenwick tree: how many digits at or before a position were already moved out

        def mark_moved(pos: int) -> None:
            i = pos + 1
            while i <= n:
                tree[i] += 1
                i += i & -i

        def moved_before(pos: int) -> int:  # moved digits at positions 0 .. pos - 1
            s, i = 0, pos
            while i > 0:
                s += tree[i]
                i -= i & -i
            return s

        where = [deque() for _ in range(10)]  # positions of each digit, left to right
        for i, ch in enumerate(num):
            where[int(ch)].append(i)
        out = []
        for _ in range(n):
            for d in range(10):  # the smallest digit that can reach the front
                if where[d]:
                    pos = where[d][0]
                    cost = pos - moved_before(pos)  # digits still in front of it
                    if cost <= k:
                        k -= cost
                        out.append(str(d))
                        where[d].popleft()
                        mark_moved(pos)
                        break
        return "".join(out)
