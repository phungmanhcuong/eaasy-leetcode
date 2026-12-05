class Solution:
    def numberOfAlternatingGroups(self, colors: List[int], queries: List[List[int]]) -> List[int]:
        n = len(colors)
        c = colors[:]
        cnt = [0] * (n + 1)  # Fenwick tree: number of runs with each length
        tot = [0] * (n + 1)  # Fenwick tree: total length of those runs
        breaks = []  # sorted; i is a break if c[i] == c[i + 1] (around the circle)

        def change(length: int, d: int) -> None:
            i = length
            while i <= n:
                cnt[i] += d
                tot[i] += d * length
                i += i & -i

        def prefix(tree: List[int], length: int) -> int:
            s = 0
            while length > 0:
                s += tree[length]
                length -= length & -length
            return s

        def gap(a: int, b: int) -> int:
            """Length of the run between break a and the next break b (wrapping around)."""
            return (b - a) % n or n

        def neighbours(p: int):
            k = bisect_left(breaks, p)
            return breaks[k - 1], breaks[k % len(breaks)]  # previous and next break, around the circle

        def add_break(p: int) -> None:
            if not breaks:
                change(n, 1)  # one break: a single run of all n tiles
                breaks.append(p)
                return
            a, b = neighbours(p)
            change(gap(a, b), -1)  # the run a..b splits into a..p and p..b
            change(gap(a, p), 1)
            change(gap(p, b), 1)
            insort(breaks, p)

        def remove_break(p: int) -> None:
            breaks.pop(bisect_left(breaks, p))
            if not breaks:
                change(n, -1)
                return
            a, b = neighbours(p)
            change(gap(a, p), -1)  # the runs a..p and p..b join into a..b
            change(gap(p, b), -1)
            change(gap(a, b), 1)

        for i in range(n):
            if c[i] == c[(i + 1) % n]:
                add_break(i)
        res = []
        for q in queries:
            if q[0] == 1:
                size = q[1]
                if not breaks:
                    res.append(n)  # the whole circle alternates: every start works
                else:
                    runs = prefix(cnt, n) - prefix(cnt, size - 1)  # runs of length at least size
                    total = prefix(tot, n) - prefix(tot, size - 1)
                    res.append(total - (size - 1) * runs)  # a run of L gives L - size + 1 groups
            else:
                i, colour = q[1], q[2]
                if c[i] == colour:
                    continue
                before = (i - 1) % n
                if c[before] == c[i]:
                    remove_break(before)
                if c[i] == c[(i + 1) % n]:
                    remove_break(i)
                c[i] = colour
                if c[before] == c[i]:
                    add_break(before)
                if c[i] == c[(i + 1) % n]:
                    add_break(i)
        return res
