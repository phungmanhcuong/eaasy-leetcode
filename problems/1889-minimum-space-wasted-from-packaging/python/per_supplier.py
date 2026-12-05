class Solution:
    def minWastedSpace(self, packages: List[int], boxes: List[List[int]]) -> int:
        p = sorted(packages)
        package_total = sum(p)
        best = inf
        for supplier in boxes:
            b = sorted(supplier)
            if b[-1] < p[-1]:
                continue  # the largest package fits in none of these boxes
            space = done = 0  # done: packages already placed
            for size in b:
                fit = bisect_right(p, size)  # packages of size <= this box
                space += size * (fit - done)  # each of the new ones gets one such box
                done = fit
            best = min(best, space - package_total)
        return -1 if best == inf else best % 1_000_000_007
